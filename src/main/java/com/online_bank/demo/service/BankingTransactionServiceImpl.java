package com.online_bank.demo.service;

import com.online_bank.demo.dto.*;
import com.online_bank.demo.entity.Transaction;
import com.online_bank.demo.entity.TransactionStatus;
import com.online_bank.demo.entity.User;
import com.online_bank.demo.exceptions.DailyLimitExceededException;
import com.online_bank.demo.exceptions.FriendNotFoundException;
import com.online_bank.demo.exceptions.TransactionNotFoundException;
import com.online_bank.demo.repository.TransactionRepository;
import com.online_bank.demo.repository.UserRepository;
import com.online_bank.demo.utils.TransactionMapper;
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

import static com.online_bank.demo.utils.EntityUtils.getUserById;

@Service
@RequiredArgsConstructor
@Log4j2
public class BankingTransactionServiceImpl implements BankingTransactionService{

    private final RestClient restClient;

    private final UserRepository userRepository;

    private final TransactionRepository transactionRepository;

    private final TransactionMapper transactionMapper;

    @Value("${bank.transaction.daily-limit:5000.00}")
    private BigDecimal dailyTransferLimit;
    @Override
    public WalletBalanceResponse getWalletBalance(Long externalUserId) {
        User user = getUserById(userRepository,externalUserId);

        return WalletBalanceResponse.builder().userFullName(user.getFullName())
                .balance(user.getBalance()).build();
    }

    @Override
    public ExternalUserResponse getFriendsList(Long externalUserId) {
        getUserById(userRepository,externalUserId);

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
    public TransferResponse processTransfer(TransferRequest request) throws FriendNotFoundException, DailyLimitExceededException {
        User sender = getUserById(userRepository, request.getSenderUserId());
        ExternalUserResponse friendsList = ExternalUserResponse.builder().externalUserList(getExternalUsers()).build();


        LocalDateTime startOfDay = LocalDate.now().atStartOfDay();
        BigDecimal currentDailyTotal = transactionRepository.calculateDailyTransferredTotal(
                sender.getId(),
                startOfDay,
                TransactionStatus.SUCCESS
        );

        ExternalUser recipientDetails = null;
        BigDecimal newTotal = currentDailyTotal.add(request.getAmount());

        try{
            if (friendsList.getExternalUserList() != null) {
                recipientDetails = friendsList.getExternalUserList().stream()
                        .filter(user -> request.getRecipientUserId().equalsIgnoreCase(user.getId().toString()))
                        .findFirst()
                        .orElseThrow(() -> new FriendNotFoundException(request.getRecipientUserId()));
            }

            if (newTotal.compareTo(dailyTransferLimit) > 0) {
                throw new DailyLimitExceededException(request.getSenderUserId());

            }

        }catch (Exception e){
            Transaction failedTransaction = Transaction.builder()
                    .sender(sender)
                    .recipientExternalId(request.getRecipientUserId())
                    .recipientName(recipientDetails != null ? recipientDetails.getName() : "Unknown Recipient") // Recipient wasn't found
                    .amount(request.getAmount())
                    .referenceNumber("TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
                    .remarks(request.getRemarks())
                    .status(TransactionStatus.FAILED) // Use your failed status enum
                    .build();
            transactionRepository.save(failedTransaction);
            throw e;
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

        return transactionMapper.toTransferResponse(transactionRepository.save(transaction));
    }

    @Override
    public Transaction getTransactionDetails(String referenceNumber, Long externalUserId) {
        getUserById(userRepository,externalUserId);

        log.info("Checking transactions with reference number: {}..",referenceNumber);
        return transactionRepository.findByReferenceNumber(referenceNumber)
                .orElseThrow(() -> new TransactionNotFoundException(referenceNumber));
    }

    @Override
    public List<TransactionHistory> getTransactionHistory(Long externalUserId) {
        getUserById(userRepository,externalUserId);

        log.info("Fetching all transactions of User: {}",externalUserId);
        return transactionRepository
                .findBySenderIdOrderByCreatedAtDesc(externalUserId)
                .stream()
                .map(transactionMapper::toHistory)
                .toList();
    }
}
