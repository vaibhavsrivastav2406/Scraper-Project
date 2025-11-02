package com.example.scraper.controller;

import com.example.scraper.service.ScraperService;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/scraper")
@CrossOrigin(origins = "http://localhost:3000")
public class ScraperController {
    private final ScraperService scraperService;

    public ScraperController(ScraperService scraperService) {
        this.scraperService = scraperService;
    }

    @GetMapping
    public List<String> scrape(@RequestParam String url) throws IOException {
        return scraperService.scrapeHeadlines(url);
    }
}
