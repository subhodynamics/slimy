package com.slimycode.services;

import com.slimycode.models.UrlMappingEntity;
import com.slimycode.repositories.UrlDataBaseRepository;
import com.slimycode.utility.HashLogic;
import org.springframework.stereotype.Service;

@Service
public class ShortnerService{

    private UrlDataBaseRepository urlDataBaseRepository; // this will give the save function jpa se leke

    public ShortnerService(UrlDataBaseRepository urlDataBaseRepository) {
        this.urlDataBaseRepository = urlDataBaseRepository;
    }

    public String shortSaver(String longUrl) {
        String hash = new HashLogic(urlDataBaseRepository).generateHash(longUrl);
        UrlMappingEntity urlMappingEntity = new UrlMappingEntity();
        urlMappingEntity.setLongUrl(longUrl);
        urlMappingEntity.setShortCode(hash);
        urlDataBaseRepository.save(urlMappingEntity);
        return hash;
    }
}
