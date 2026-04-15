package com.hoya.domain;

import com.hoya.common.StringTool;
import lombok.Getter;

@Getter
public class User {
    private final String name;

    public User(String name) {
        // common 모듈의 유틸을 내부에서 사용
        this.name = StringTool.normalize(name);
    }
}
