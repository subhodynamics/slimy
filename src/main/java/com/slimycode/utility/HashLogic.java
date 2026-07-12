package com.slimycode.utility;

import lombok.experimental.UtilityClass;

import static com.slimycode.constants.SpringConstants.ALLOWED_CHARS;

@UtilityClass
public class HashLogic {

    public static String generateHash(String longUrl) {
        int hash = longUrl.hashCode();
        return toBase62(Math.abs(hash));
    }

    private static String toBase62(int num) {
        String allowedChars = ALLOWED_CHARS;
        StringBuilder sb = new StringBuilder();
        while (num > 0) {
            sb.append(allowedChars.charAt(num % 62));
            num /= 62;
        }
        return sb.reverse().toString();
    }
}
