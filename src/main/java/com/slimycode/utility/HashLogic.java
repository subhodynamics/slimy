package com.slimycode.utility;

import com.slimycode.repositories.UrlDataBaseRepository;
import org.springframework.stereotype.Component;

import static com.slimycode.constants.SpringConstants.ALLOWED_CHARS;

@Component
public class HashLogic {

    private final UrlDataBaseRepository urlDataBaseRepository;

    public HashLogic(UrlDataBaseRepository urlDataBaseRepository) {
        this.urlDataBaseRepository = urlDataBaseRepository;
    }

    public String generateHash(String longUrl) {
        int hash = longUrl.hashCode();
        String shortCode = toBase62(Math.abs(hash));
        if (codeCollision(shortCode)){
            return generateHash(longUrl + System.currentTimeMillis());
        } else {
            return shortCode;
        }
    }

    private String toBase62(int num) {  // Remove 'static'
        String allowedChars = ALLOWED_CHARS;
        StringBuilder sb = new StringBuilder();
        while (num > 0) {
            sb.append(allowedChars.charAt(num % 62));
            num /= 62;
        }
        return sb.reverse().toString();
    }

    private boolean codeCollision(String shortCode) {  // Remove 'static'
        return urlDataBaseRepository.findByShortCode(shortCode).isPresent();
    }
}