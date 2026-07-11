package com.slimycode.services;

import com.slimycode.utility.HashLogic;

public class ShortnerService {

    public String generateHash(String longUrl) {
        return HashLogic.generateHash(longUrl);
    }
}
