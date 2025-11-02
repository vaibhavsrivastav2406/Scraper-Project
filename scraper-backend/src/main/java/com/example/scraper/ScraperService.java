package com.example.scraper.service;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.scraper.model.ScrapedData;
import com.example.scraper.repository.ScrapedDataRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ScraperService {

    @Autowired
    private ScrapedDataRepository scrapedDataRepository;

    public List<ScrapedData> scrapeWebsite(String url) {
        List<ScrapedData> dataList = new ArrayList<>();
        try {
            Document doc = Jsoup.connect(url).get();
            Elements headlines = doc.select("h2, h3");

            for (var headline : headlines) {
                String text = headline.text();
                String link = headline.select("a[href]").attr("abs:href");
                ScrapedData data = new ScrapedData(
                        text,
                        link.isEmpty() ? url : link,
                        url,
                        LocalDateTime.now()
                );
                dataList.add(data);
                scrapedDataRepository.save(data);
            }
            System.out.println("✅ Scraped " + url + " — " + dataList.size() + " items saved");
        } catch (Exception e) {
            System.out.println("⚠️ Error scraping " + url + ": " + e.getMessage());
        }
        return dataList;
    }

    public List<String> scrapeHeadlines(String url) {
        return List.of();
    }
}
