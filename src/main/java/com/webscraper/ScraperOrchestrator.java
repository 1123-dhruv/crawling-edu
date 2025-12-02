package com.webscraper;

import com.webscraper.models.Course;
import com.webscraper.scrapers.*;
import com.webscraper.utils.CourseCSVWriter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

/**
 * Orchestrator for managing concurrent scraping of multiple websites
 */
public class ScraperOrchestrator {
    private static final Logger logger = LoggerFactory.getLogger(ScraperOrchestrator.class);
    private final ExecutorService executorService;
    private final List<BaseScraper> scrapers;

    public ScraperOrchestrator() {
        // Create thread pool with 5 threads (one for each website)
        this.executorService = Executors.newFixedThreadPool(5);
        this.scrapers = new ArrayList<>();

        // Initialize all scrapers
        scrapers.add(new EdXScraper());
        scrapers.add(new CourseraScraper());
        scrapers.add(new UdacityScraper());
        scrapers.add(new KhanAcademyScraper());
        scrapers.add(new HarvardScraper());

        logger.info("ScraperOrchestrator initialized with {} scrapers", scrapers.size());
    }

    /**
     * Start scraping all websites concurrently
     */
    public void startScraping() {
        logger.info("Starting concurrent scraping of all websites...");

        // Reset CSV file before starting
        CourseCSVWriter.resetCSV();

        // Create a list to hold futures
        List<Future<List<Course>>> futures = new ArrayList<>();

        // Submit all scraping tasks
        for (BaseScraper scraper : scrapers) {
            Future<List<Course>> future = executorService.submit(() -> {
                try {
                    logger.info("Starting scraper: {}", scraper.getClass().getSimpleName());
                    List<Course> courses = scraper.scrape();
                    
                    // Write to CSV immediately after scraping
                    if (!courses.isEmpty()) {
                        CourseCSVWriter.writeCourses(courses, scraper.getClass().getSimpleName());
                    }
                    
                    return courses;
                } catch (Exception e) {
                    logger.error("Error in scraper {}: {}", scraper.getClass().getSimpleName(), e.getMessage(), e);
                    return new ArrayList<>();
                }
            });
            futures.add(future);
        }

        // Wait for all tasks to complete and collect results
        int totalCourses = 0;
        for (int i = 0; i < futures.size(); i++) {
            try {
                Future<List<Course>> future = futures.get(i);
                List<Course> courses = future.get(10, TimeUnit.MINUTES); // 10 minute timeout per scraper
                totalCourses += courses.size();
                logger.info("Scraper {} completed. Collected {} courses", 
                    scrapers.get(i).getClass().getSimpleName(), courses.size());
            } catch (TimeoutException e) {
                logger.error("Scraper {} timed out", scrapers.get(i).getClass().getSimpleName());
            } catch (Exception e) {
                logger.error("Error getting results from scraper {}: {}", 
                    scrapers.get(i).getClass().getSimpleName(), e.getMessage());
            }
        }

        logger.info("All scraping tasks completed. Total courses collected: {}", totalCourses);
        shutdown();
    }

    /**
     * Shutdown the executor service
     */
    private void shutdown() {
        logger.info("Shutting down executor service...");
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(60, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
            Thread.currentThread().interrupt();
        }
        logger.info("Executor service shut down successfully");
    }
}
