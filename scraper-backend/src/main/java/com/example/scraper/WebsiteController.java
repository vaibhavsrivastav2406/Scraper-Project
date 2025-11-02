package com.example.scraper.controller;

import com.example.scraper.model.Website;
import com.example.scraper.service.WebsiteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/websites")
@CrossOrigin(origins = "http://localhost:3000")
public class WebsiteController {
    private final WebsiteService websiteService;

    public WebsiteController(WebsiteService websiteService) {
        this.websiteService = websiteService;
    }

    @GetMapping
    public List<Website> getAllWebsites() {
        return websiteService.getAllWebsites();
    }

    @GetMapping("/{id}")
    public Optional<Website> getWebsite(@PathVariable Long id) {
        return websiteService.getWebsiteById(id);
    }

    @PostMapping
    public Website addWebsite(@RequestBody Website website) {
        return websiteService.addWebsite(website);
    }

    @PutMapping("/{id}")
    public Website updateWebsite(@PathVariable Long id, @RequestBody Website website) {
        return websiteService.updateWebsite(id, website);
    }

    @DeleteMapping("/{id}")
    public void deleteWebsite(@PathVariable Long id) {
        websiteService.deleteWebsite(id);
    }
}
