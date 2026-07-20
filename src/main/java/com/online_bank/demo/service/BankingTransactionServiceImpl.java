package com.online_bank.demo.service;

import com.online_bank.demo.dto.ExternalUser;
import com.online_bank.demo.dto.ExternalUserResponse;
import com.online_bank.demo.dto.TransferRequest;
import com.online_bank.demo.dto.WalletBalanceResponse;
import com.online_bank.demo.entity.Transaction;
import com.online_bank.demo.entity.TransactionStatus;
import com.online_bank.demo.entity.User;
import com.online_bank.demo.exceptions.DailyLimitExceededException;
import com.online_bank.demo.exceptions.FriendNotFoundException;
import com.online_bank.demo.repository.TransactionRepository;
import com.online_bank.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static com.online_bank.demo.utils.EntityUtils.getUserByExternalId;

@Service
@RequiredArgsConstructor
@Log4j2
public class BankingTransactionServiceImpl implements BankingTransactionService{

    private final RestClient restClient;

    private final UserRepository userRepository;

    private final TransactionRepository transactionRepository;

    @Value("${bank.transaction.daily-limit:5000.00}")
    private BigDecimal dailyTransferLimit;
    @Override
    public WalletBalanceResponse getWalletBalance(String externalUserId) {
        User user = getUserByExternalId(userRepository,externalUserId);

        return WalletBalanceResponse.builder().userFullName(user.getFullName())
                .balance(user.getBalance()).build();
    }

    @Override
    public ExternalUserResponse getFriendsList(String externalUserId) {
        getUserByExternalId(userRepository,externalUserId);

        List<ExternalUser> users = getExternalUsers();

        return ExternalUserResponse.builder().externalUserList(users).build();
    }

    private List<ExternalUser> getExternalUsers() {
        log.info("Fetching friends List..");
        return restClient.get()
                .uri("https://jsonplaceholder.typicode.com/users")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {
                });
    }

    @Override
    @Transactional
    public Transaction processTransfer(TransferRequest request) {
        User sender = getUserByExternalId(userRepository, request.getSenderUserId());
        ExternalUserResponse friendsList = ExternalUserResponse.builder().externalUserList(getExternalUsers()).build();


        LocalDateTime startOfDay = LocalDate.now().atStartOfDay();
        BigDecimal currentDailyTotal = transactionRepository.calculateDailyTransferredTotal(
                sender.getId(),
                startOfDay,
                TransactionStatus.SUCCESS
        );

        BigDecimal newTotal = currentDailyTotal.add(request.getAmount());
        if (newTotal.compareTo(dailyTransferLimit) > 0) {
            throw new DailyLimitExceededException(request.getSenderUserId());

        }

        ExternalUser recipientDetails = null;
        if (friendsList.getExternalUserList() != null) {
            recipientDetails = friendsList.getExternalUserList().stream()
                    .filter(user -> request.getRecipientUserId().equalsIgnoreCase(user.getId().toString()))
                    .findFirst()
                    .orElseThrow(() -> new FriendNotFoundException(request.getRecipientUserId()));
        }
        

        sender.setBalance(sender.getBalance().subtract(request.getAmount()));
        userRepository.save(sender);


        Transaction transaction = Transaction.builder()
                .sender(sender)
                .recipientExternalId(request.getRecipientUserId())
                .recipientName(recipientDetails.getName())
                .amount(request.getAmount())
                .referenceNumber("TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
                .remarks(request.getRemarks())
                .status(TransactionStatus.SUCCESS)
                .build();

        return transactionRepository.save(transaction);
    }
}
