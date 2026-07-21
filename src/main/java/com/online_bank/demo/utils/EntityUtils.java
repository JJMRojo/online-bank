package com.online_bank.demo.utils;

import com.online_bank.demo.entity.User;
import com.online_bank.demo.exceptions.UserNotFoundException;
import com.online_bank.demo.repository.UserRepository;
import lombok.experimental.UtilityClass;
import lombok.extern.log4j.Log4j2;

@UtilityClass
@Log4j2
public final class EntityUtils {

    public static User getUserById(UserRepository repository, Long userId) {
        log.info("Checking if User Id Exist: {}", userId);
        return repository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
    }
}
