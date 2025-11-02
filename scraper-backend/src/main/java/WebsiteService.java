package com.example.scraper.service;

import com.example.scraper.model.Website;
import com.example.scraper.repository.WebsiteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WebsiteService {
    private final WebsiteRepository websiteRepository;

    public WebsiteService(WebsiteRepository websiteRepository) {
        this.websiteRepository = websiteRepository;
    }

    public List<Website> getAllWebsites() {
        return websiteRepository.findAll();
    }

    public Optional<Website> getWebsiteById(Long id) {
        return websiteRepository.findById(id);
    }

    public Website addWebsite(Website website) {
        return websiteRepository.save(website);
    }

    public void deleteWebsite(Long id) {
        websiteRepository.deleteById(id);
    }

    public Website updateWebsite(Long id, Website newWebsite) {
        return websiteRepository.findById(id)
                .map(website -> {
                    website.setName(newWebsite.getName());
                    website.setUrl(newWebsite.getUrl());
                    website.setCategory(newWebsite.getCategory());
                    return websiteRepository.save(website);
                }).orElseGet(() -> {
                    newWebsite.setId(id);
                    return websiteRepository.save(newWebsite);
                });
    }
}
