package com.slimycode.services;

import com.slimycode.models.UrlMappingEntity;
import com.slimycode.repositories.UrlDataBaseRepository;
import org.springframework.stereotype.Service;

@Service
public class ExpanderService {
    private UrlDataBaseRepository urlDataBaseRepository;
    public ExpanderService(UrlDataBaseRepository urlDataBaseRepository) {
        this.urlDataBaseRepository = urlDataBaseRepository;
    }

    public String expandUrl(String shortCode) {
        UrlMappingEntity urlMappingEntity = urlDataBaseRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new RuntimeException("Short code not found"));
        urlMappingEntity.setClickCount(urlMappingEntity.getClickCount() + 1);
        urlDataBaseRepository.save(urlMappingEntity);
        return urlMappingEntity.getLongUrl();
    }
}
