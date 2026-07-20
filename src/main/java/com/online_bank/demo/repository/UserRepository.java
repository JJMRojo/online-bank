package com.online_bank.demo.repository;

import com.online_bank.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByExternalUserId(String externalUserId);

    Optional<User> findByEmail(String email);

    boolean existsByExternalUserId(String externalUserId);

    boolean existsByEmail(String email);

}
