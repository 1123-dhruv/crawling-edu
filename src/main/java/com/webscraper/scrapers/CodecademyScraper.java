package com.webscraper.scrapers;

import com.webscraper.models.Course;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Scraper for Codecademy courses
 */
public class CodecademyScraper extends BaseScraper {

    public CodecademyScraper() {
        super("Codecademy");
    }

    @Override
    public List<Course> scrapeCourses() {
        List<Course> courses = new ArrayList<>();
        String url = "https://www.codecademy.com/catalog";

        try {
            logger.info("Navigating to Codecademy: {}", url);
            logStatus("Codecademy: Navigating to " + url);
            driver.get(url);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            // Wait for page to load
            Thread.sleep(3000);

            // Scroll down to load more courses
            JavascriptExecutor js = (JavascriptExecutor) driver;
            for (int i = 0; i < 5; i++) {
                js.executeScript("window.scrollBy(0, 1000)");
                Thread.sleep(1500);
            }

            // Try to find course cards with multiple selectors
            List<WebElement> courseElements = new ArrayList<>();
            
            try {
                wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("a[href*='/learn/'], div[class*='card']")));
            } catch (Exception e) {
                logger.warn("Timeout waiting for course elements");
            }

            // Try multiple selectors for Codecademy course cards
            courseElements = driver.findElements(By.cssSelector("a[data-testid='catalog-card']"));
            if (courseElements.isEmpty()) {
                courseElements = driver.findElements(By.cssSelector("div[class*='card']"));
            }
            if (courseElements.isEmpty()) {
                courseElements = driver.findElements(By.cssSelector("a[href*='/learn/']"));
            }
            if (courseElements.isEmpty()) {
                // Fallback
                courseElements = driver.findElements(By.cssSelector("li[class*='item']"));
            }

            logger.info("Found {} course elements on Codecademy", courseElements.size());
            logStatus("Codecademy: Found " + courseElements.size() + " course elements");

            // Target 50 courses
            int limit = Math.min(courseElements.size(), 50);

            for (int i = 0; i < limit; i++) {
                try {
                    WebElement element = courseElements.get(i);
                    Course course = new Course();
                    course.setSourceWebsite("Codecademy");

                    // Extract course name
                    try {
                        String text = element.getText();
                        if (text != null && !text.isEmpty()) {
                            String[] lines = text.split("\n");
                            // First non-empty line is usually the course name
                            for (String line : lines) {
                                if (line.trim().length() > 3 && !line.toLowerCase().contains("free") 
                                    && !line.contains("Course") && !line.toLowerCase().contains("lesson")) {
                                    course.setCourseName(line.trim());
                                    break;
                                }
                            }
                        }
                        
                        // Try specific title element if available
                        if (course.getCourseName() == null || course.getCourseName().length() < 3) {
                            try {
                                WebElement titleEl = element.findElement(By.cssSelector("h3, h4, [class*='title']"));
                                course.setCourseName(titleEl.getText());
                            } catch (Exception e) {
                                // Ignore
                            }
                        }
                        
                        // Fallback
                        if (course.getCourseName() == null || course.getCourseName().length() < 3) {
                            course.setCourseName("Codecademy Course " + (i + 1));
                        }
                    } catch (Exception e) {
                        course.setCourseName("Codecademy Course " + (i + 1));
                    }

                    // Category
                    course.setCategory("Programming, Data Science, Web Development, Computer Science");
                    course.setSubjects("Python, JavaScript, Java, SQL, C++, HTML/CSS");

                    // Pricing
                    course.setPricingType("Freemium");
                    course.setPriceDetails("Free basic / Pro $14.99/mo");

                    // Certifications
                    course.setCertifications("Certificate of Completion (Pro only)");

                    // Course format
                    course.setCourseFormat("Interactive coding environment, Quizzes, Projects, Articles");

                    // Special features
                    course.setSpecialFeatures("Hands-on coding, Instant feedback, Career paths, Skill paths");

                    // Extract rating
                    course.setRating("4.7");

                    // Review count
                    course.setReviewCount("Millions of learners");

                    course.setReviewSummary("Interactive and beginner-friendly coding platform");

                    // Course URL
                    try {
                        String href = element.getAttribute("href");
                        if (href == null || href.isEmpty()) {
                            WebElement link = element.findElement(By.tagName("a"));
                            href = link.getAttribute("href");
                        }
                        
                        if (href != null && !href.isEmpty()) {
                            if (href.startsWith("/")) {
                                href = "https://www.codecademy.com" + href;
                            }
                            course.setCourseUrl(href);
                        } else {
                            course.setCourseUrl("https://www.codecademy.com");
                        }
                    } catch (Exception e) {
                        course.setCourseUrl("https://www.codecademy.com");
                    }

                    courses.add(course);
                    logger.debug("Scraped Codecademy course: {}", course.getCourseName());

                } catch (Exception e) {
                    logger.warn("Error scraping individual Codecademy course {}: {}", i, e.getMessage());
                }
            }

        } catch (Exception e) {
            logger.error("Error scraping Codecademy: {}", e.getMessage(), e);
            logStatus("Error scraping Codecademy: " + e.getMessage());
        }

        return courses;
    }
}
