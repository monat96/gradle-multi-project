package com.hoya.api;

import com.hoya.domain.User;
import org.apache.commons.lang3.StringUtils;

public class UserService {

    public User createUser(String rawName) {
        String trimmed = StringUtils.strip(rawName);
        return new User(trimmed);
    }
}
