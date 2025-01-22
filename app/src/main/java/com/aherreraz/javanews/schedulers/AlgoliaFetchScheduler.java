package com.aherreraz.javanews.schedulers;

import com.aherreraz.javanews.services.ArticleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class AlgoliaFetchScheduler {
    private final ArticleService service;

    @Scheduled(cron = "${algolia.fetch-schedule}")
    public void fetchArticles() {
        log.info("Fetching latest java news...");
        service.fetchLatestArticles();
    }
}
