package com.example.scraper;

import com.example.scraper.service.ScraperService;
import com.example.scraper.model.Website;
import com.example.scraper.repository.WebsiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SchedulerService {

    @Autowired
    private ScraperService scraperService;

    @Autowired
    private WebsiteRepository websiteRepository;

    // runs every 6 hours
    @Scheduled(fixedRate = 21600000)
    public void scrapeAllWebsites() {
        List<Website> websites = websiteRepository.findAll();
        for (Website site : websites) {
            try {
                scraperService.scrapeWebsite(site.getUrl());
            } catch (Exception e) {
                System.out.println("⚠️ Error scraping " + site.getUrl() + ": " + e.getMessage());
            }
        }
    }
}

