package com.example.scraper.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class ScrapedData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String url;
    private String source;
    private LocalDateTime scrapedAt;

    public ScrapedData() {}

    public ScrapedData(String title, String url, String source, LocalDateTime scrapedAt) {
        this.title = title;
        this.url = url;
        this.source = source;
        this.scrapedAt = scrapedAt;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
    public LocalDateTime getScrapedAt() { return scrapedAt; }
    public void setScrapedAt(LocalDateTime scrapedAt) { this.scrapedAt = scrapedAt; }
}
