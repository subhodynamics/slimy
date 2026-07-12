package com.slimycode.services;

import com.slimycode.models.UrlMappingEntity;
import com.slimycode.repositories.UrlDataBaseRepository;
import com.slimycode.utility.HashLogic;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class ShortnerService{

    private UrlDataBaseRepository urlDataBaseRepository; // this will give the save function jpa se leke
    private RedisTemplate<String, String> redisTemplate;

    private static final long CACHE_TTL = 86400;

    public ShortnerService(UrlDataBaseRepository urlDataBaseRepository, RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
        this.urlDataBaseRepository = urlDataBaseRepository;
    }

    public String shortSaver(String longUrl) {
        String hash = new HashLogic(urlDataBaseRepository).generateHash(longUrl);
        UrlMappingEntity urlMappingEntity = new UrlMappingEntity();
        urlMappingEntity.setLongUrl(longUrl);
        urlMappingEntity.setShortCode(hash);

        urlDataBaseRepository.save(urlMappingEntity);
        redisTemplate.opsForValue().set(hash, longUrl, CACHE_TTL);
        return hash;
    }
}
