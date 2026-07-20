package com.online_bank.demo.utils;

import com.online_bank.demo.entity.User;
import com.online_bank.demo.exceptions.UserNotFoundException;
import com.online_bank.demo.repository.UserRepository;
import lombok.experimental.UtilityClass;
import lombok.extern.log4j.Log4j2;

@UtilityClass
@Log4j2
public final class EntityUtils {

    public static User getUserByExternalId(UserRepository repository, String externalUserId) {
        log.info("Checking if External User Id Exist: {}", externalUserId);
        return repository.findByExternalUserId(externalUserId)
                .orElseThrow(() -> new UserNotFoundException(externalUserId));
    }
}
