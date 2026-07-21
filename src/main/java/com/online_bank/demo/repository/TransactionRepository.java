package com.online_bank.demo.repository;

import com.online_bank.demo.entity.Transaction;
import com.online_bank.demo.entity.TransactionStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    /**
     * Calculates total transferred amount by a specific sender ID starting from startOfDay for successful transfers.
     */
    @Query("""
        SELECT COALESCE(SUM(t.amount), 0) 
        FROM Transaction t 
        WHERE t.sender.id = :senderId 
          AND t.createdAt >= :startOfDay 
          AND t.status = :status
    """)
    BigDecimal calculateDailyTransferredTotal(
            @Param("senderId") Long senderId,
            @Param("startOfDay") LocalDateTime startOfDay,
            @Param("status") TransactionStatus status
    );
    Optional<Transaction> findByReferenceNumber(String referenceNumber);

    List<Transaction> findBySenderIdOrderByCreatedAtDesc(Long senderId);
}
