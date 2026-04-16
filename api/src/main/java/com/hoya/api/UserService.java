package com.hoya.api;

import com.hoya.domain.User;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    public User createUser(String rawName) {
        return new User(rawName);
    }
}
