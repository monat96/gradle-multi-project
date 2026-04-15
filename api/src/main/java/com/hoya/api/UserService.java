package com.hoya.api;

import com.hoya.domain.User;

public class UserService {

    public User createUser(String rawName) {
        return new User(rawName);
    }
}
