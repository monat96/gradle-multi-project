package com.hoya.api;

import com.hoya.common.StringTool;
import com.hoya.domain.User;

public class UserService {

    public User createUser(String rawName) {
        String preprocessed = StringTool.normalize(rawName);
        return new User(preprocessed);
    }
}
