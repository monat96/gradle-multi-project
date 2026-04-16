package com.hoya.common;

import lombok.experimental.UtilityClass;
import org.apache.commons.lang3.StringUtils;

@UtilityClass
public class StringTool {
    public static String normalize(String input) {
        return StringUtils.capitalize(StringUtils.strip(input));
    }
}
