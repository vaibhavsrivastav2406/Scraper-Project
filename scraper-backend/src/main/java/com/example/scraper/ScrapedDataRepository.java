package com.example.scraper.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.scraper.model.ScrapedData;

public interface ScrapedDataRepository extends JpaRepository<ScrapedData, Long> {
}
