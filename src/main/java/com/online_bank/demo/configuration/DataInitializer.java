package com.online_bank.demo.configuration;

import com.online_bank.demo.entity.User;
import com.online_bank.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner init(UserRepository userRepository) {
        return args -> {

            if (userRepository.count() == 0) {

                User user = User.builder()
                        .externalUserId("USER001")
                        .firstName("JJ")
                        .lastName("Rojo")
                        .email("jj.rojo@email.com")
                        .balance(new BigDecimal("10000.00"))
                        .build();

                userRepository.save(user);
            }
        };
    }
}
