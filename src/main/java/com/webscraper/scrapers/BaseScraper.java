package com.webscraper.scrapers;

import com.webscraper.models.Course;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Base abstract class for all website scrapers
 */
public abstract class BaseScraper {
    protected static final Logger logger = LoggerFactory.getLogger(BaseScraper.class);
    protected WebDriver driver;
    protected String websiteName;

    public BaseScraper(String websiteName) {
        this.websiteName = websiteName;
    }

    /**
     * Initialize WebDriver with Selenium Grid
     */
    protected void initializeDriver() {
        try {
            // Get Selenium Hub URL from environment or use default
            String seleniumHubUrl = System.getenv("SELENIUM_HUB_URL");
            if (seleniumHubUrl == null || seleniumHubUrl.isEmpty()) {
                seleniumHubUrl = "http://localhost:4444";
            }

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--disable-gpu");
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36");

            driver = new RemoteWebDriver(new URL(seleniumHubUrl), options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

            logger.info("WebDriver initialized for {} using Selenium Hub at {}", websiteName, seleniumHubUrl);
        } catch (Exception e) {
            logger.error("Error initializing WebDriver for {}: {}", websiteName, e.getMessage());
            throw new RuntimeException("Failed to initialize WebDriver", e);
        }
    }

    /**
     * Close WebDriver
     */
    protected void closeDriver() {
        if (driver != null) {
            try {
                driver.quit();
                logger.info("WebDriver closed for {}", websiteName);
            } catch (Exception e) {
                logger.error("Error closing WebDriver for {}: {}", websiteName, e.getMessage());
            }
        }
    }

    /**
     * Abstract method to scrape courses - must be implemented by each scraper
     */
    public abstract List<Course> scrapeCourses();

    /**
     * Main scraping workflow
     */
    public List<Course> scrape() {
        List<Course> courses = new ArrayList<>();
        try {
            logger.info("Starting scraping for {}", websiteName);
            initializeDriver();
            courses = scrapeCourses();
            logger.info("Completed scraping for {}. Found {} courses", websiteName, courses.size());
        } catch (Exception e) {
            logger.error("Error during scraping for {}: {}", websiteName, e.getMessage(), e);
        } finally {
            closeDriver();
        }
        return courses;
    }

    /**
     * Helper method to safely sleep
     */
    protected void sleep(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.warn("Sleep interrupted for {}", websiteName);
        }
    }

    /**
     * Log status to a separate text file for easier monitoring
     */
    protected void logStatus(String message) {
        try (java.io.PrintWriter out = new java.io.PrintWriter(new java.io.FileWriter("scraper_status.txt", true))) {
            String timestamp = java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            out.println(timestamp + ": " + message);
        } catch (java.io.IOException e) {
            logger.error("Failed to write to status file: {}", e.getMessage());
        }
    }

    /**
     * Log current page details for debugging
     */
    protected void logPageDetails() {
        if (driver != null) {
            String url = driver.getCurrentUrl();
            String title = driver.getTitle();
            logger.info("Current Page - URL: {}, Title: {}", url, title);
            logStatus(websiteName + ": Current Page - " + title);
        }
    }
}
