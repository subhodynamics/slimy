package com.slimycode.repositories;

import com.slimycode.models.UrlMappingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UrlDataBaseRepository extends JpaRepository<UrlMappingEntity, Long>{
    Optional<UrlMappingEntity> findByShortCode(String shortCode);
}
