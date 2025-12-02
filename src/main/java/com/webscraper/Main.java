package com.webscraper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main application entry point for the multi-website course scraper
 */
public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("=================================================");
        logger.info("  Multi-Website Course Scraper Application");
        logger.info("=================================================");
        logger.info("Scraping courses from:");
        logger.info("  1. edX");
        logger.info("  2. Coursera");
        logger.info("  3. Udacity");
        logger.info("  4. Khan Academy");
        logger.info("  5. Harvard Online Learning");
        logger.info("=================================================");

        try {
            // Check Selenium Hub connection
            String seleniumHubUrl = System.getenv("SELENIUM_HUB_URL");
            if (seleniumHubUrl == null || seleniumHubUrl.isEmpty()) {
                seleniumHubUrl = "http://localhost:4444";
            }
            logger.info("Using Selenium Hub at: {}", seleniumHubUrl);

            // Create and start the orchestrator
            ScraperOrchestrator orchestrator = new ScraperOrchestrator();
            
            long startTime = System.currentTimeMillis();
            orchestrator.startScraping();
            long endTime = System.currentTimeMillis();

            long durationSeconds = (endTime - startTime) / 1000;
            logger.info("=================================================");
            logger.info("Scraping completed successfully!");
            logger.info("Total time: {} seconds ({} minutes)", durationSeconds, durationSeconds / 60);
            logger.info("Output file: output.csv");
            logger.info("=================================================");

        } catch (Exception e) {
            logger.error("Fatal error in main application: {}", e.getMessage(), e);
            System.exit(1);
        }
    }
}
