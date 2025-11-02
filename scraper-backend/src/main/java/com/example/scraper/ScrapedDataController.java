package com.example.scraper.controller;

import com.example.scraper.model.ScrapedData;
import com.example.scraper.repository.ScrapedDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/scraped-data")
@CrossOrigin(origins = "*")
public class ScrapedDataController {

    @Autowired
    private ScrapedDataRepository scrapedDataRepository;

    @GetMapping
    public List<ScrapedData> getAllData() {
        return scrapedDataRepository.findAll();
    }
}
