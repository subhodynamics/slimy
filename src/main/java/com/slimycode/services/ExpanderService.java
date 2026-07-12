package com.slimycode.services;

import com.slimycode.models.UrlMappingEntity;
import com.slimycode.repositories.UrlDataBaseRepository;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class ExpanderService {
    private UrlDataBaseRepository urlDataBaseRepository;
    private RedisTemplate<String, String> redisTemplate;

    public ExpanderService(UrlDataBaseRepository urlDataBaseRepository, RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
        this.urlDataBaseRepository = urlDataBaseRepository;
    }

    public String expandUrl(String shortCode) {

        String cachedLongUrl = redisTemplate.opsForValue().get(shortCode);
        if (cachedLongUrl != null) {
            return cachedLongUrl;
        }

        UrlMappingEntity urlMappingEntity = urlDataBaseRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new RuntimeException("Short code not found"));

        urlMappingEntity.setClickCount(urlMappingEntity.getClickCount() + 1);
        urlDataBaseRepository.save(urlMappingEntity);
        String longUrl = urlMappingEntity.getLongUrl();
        redisTemplate.opsForValue().set(shortCode, longUrl);
        return longUrl;
    }
}
