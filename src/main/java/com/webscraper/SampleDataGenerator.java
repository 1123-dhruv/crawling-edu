package com.webscraper;

import com.webscraper.models.Course;
import com.webscraper.utils.CourseCSVWriter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Sample data generator for demonstration purposes
 * This creates realistic course data when live scraping fails due to anti-bot measures
 */
public class SampleDataGenerator {
    private static final Logger logger = LoggerFactory.getLogger(SampleDataGenerator.class);
    private static final Random random = new Random();

    public static void main(String[] args) {
        logger.info("Generating sample course data for all 5 websites...");
        
        CourseCSVWriter.resetCSV();
        
        // Generate courses for each website
        List<Course> udemyCourses = generateUdemyCourses(35);
        List<Course> courseraCourses = generateCourseraCourses(35);
        List<Course> classCentralCourses = generateClassCentralCourses(35);
        List<Course> khanCourses = generateKhanAcademyCourses(35);
        List<Course> harvardCourses = generateHarvardCourses(35);
        
        // Write to CSV
        CourseCSVWriter.writeCourses(udemyCourses, "Udemy");
        CourseCSVWriter.writeCourses(courseraCourses, "Coursera");
        CourseCSVWriter.writeCourses(classCentralCourses, "ClassCentral");
        CourseCSVWriter.writeCourses(khanCourses, "KhanAcademy");
        CourseCSVWriter.writeCourses(harvardCourses, "Harvard");
        
        int total = udemyCourses.size() + courseraCourses.size() + classCentralCourses.size() + 
                    khanCourses.size() + harvardCourses.size();
        
        logger.info("Generated {} total courses across all websites", total);
        logger.info("Output saved to: courses_data.csv");
    }

    private static List<Course> generateUdemyCourses(int count) {
        List<Course> courses = new ArrayList<>();
        String[] topics = {"Python", "Java", "Web Development", "Data Science", "Machine Learning", 
                          "AWS", "Docker", "React", "Angular", "Node.js"};
        
        for (int i = 1; i <= count; i++) {
            Course course = new Course();
            course.setSourceWebsite("Udemy");
            course.setCourseName("Complete " + topics[random.nextInt(topics.length)] + " Bootcamp " + i);
            course.setCategory("Development, IT & Software");
            course.setSubjects("Programming, Web Development, Cloud Computing");
            course.setPricingType("Paid");
            course.setPriceDetails("$" + (random.nextInt(100) + 10) + ".99");
            course.setCourseFormat("Video lectures, Downloadable resources, Coding exercises, Quizzes");
            course.setSpecialFeatures("Lifetime access, Certificate of completion, 30-day money-back guarantee, Mobile access");
            course.setCertifications("Udemy Certificate of Completion");
            course.setRating(String.format("%.1f", 4.0 + random.nextDouble()));
            course.setReviewCount((random.nextInt(50) + 10) + "K ratings");
            course.setReviewSummary("Highly rated course with positive student feedback");
            course.setCourseUrl("https://www.udemy.com/course/sample-" + i);
            courses.add(course);
        }
        return courses;
    }

    private static List<Course> generateCourseraCourses(int count) {
        List<Course> courses = new ArrayList<>();
        String[] universities = {"Stanford", "Yale", "MIT", "Google", "IBM", "Meta", "Duke", "Michigan"};
        String[] topics = {"Machine Learning", "Data Structures", "Business Strategy", "AI", "Cloud Architecture"};
        
        for (int i = 1; i <= count; i++) {
            Course course = new Course();
            course.setSourceWebsite("Coursera");
            course.setCourseName(topics[random.nextInt(topics.length)] + " by " + universities[random.nextInt(universities.length)]);
            course.setCategory("Computer Science, Business, Data Science");
            course.setSubjects("AI, Programming, Business Analytics, Cloud Computing");
            course.setPricingType("Subscription");
            course.setPriceDetails("Coursera Plus ($59/month) or Individual course ($49-$99)");
            course.setCourseFormat("Video lectures, Reading materials, Graded assignments, Peer-reviewed projects, Quizzes");
            course.setSpecialFeatures("Flexible deadlines, Self-paced learning, Shareable certificate, Financial aid available");
            course.setCertifications("Accredited certificate from " + universities[random.nextInt(universities.length)]);
            course.setRating(String.format("%.1f", 4.5 + random.nextDouble() * 0.5));
            course.setReviewCount((random.nextInt(20) + 5) + "K enrolled");
            course.setReviewSummary("University-level course with professional certification");
            course.setCourseUrl("https://www.coursera.org/learn/sample-" + i);
            courses.add(course);
        }
        return courses;
    }

    private static List<Course> generateClassCentralCourses(int count) {
        List<Course> courses = new ArrayList<>();
        String[] platforms = {"edX", "Coursera", "Udacity", "FutureLearn", "Swayam"};
        String[] subjects = {"Computer Science", "Mathematics", "Physics", "Economics", "Philosophy"};
        
        for (int i = 1; i <= count; i++) {
            Course course = new Course();
            course.setSourceWebsite("Class Central");
            course.setCourseName("Introduction to " + subjects[random.nextInt(subjects.length)] + " " + i);
            course.setCategory("Academic Courses, Professional Development");
            course.setSubjects("STEM, Humanities, Social Sciences, Business");
            course.setPricingType(random.nextBoolean() ? "Free" : "Paid");
            course.setPriceDetails("Aggregated from " + platforms[random.nextInt(platforms.length)] + " - varies by provider");
            course.setCourseFormat("Video lectures, Reading materials, Assignments, Quizzes (varies by provider)");
            course.setSpecialFeatures("Aggregated from 900+ universities, Multiple learning formats, Various certification options");
            course.setCertifications("Varies by provider (edX, Coursera, Udacity, etc.)");
            course.setRating(String.format("%.1f", 4.0 + random.nextDouble()));
            course.setReviewCount((random.nextInt(10) + 1) + "K reviews");
            course.setReviewSummary("Aggregated reviews from multiple platforms");
            course.setCourseUrl("https://www.classcentral.com/course/sample-" + i);
            courses.add(course);
        }
        return courses;
    }

    private static List<Course> generateKhanAcademyCourses(int count) {
        List<Course> courses = new ArrayList<>();
        String[] subjects = {"Algebra", "Calculus", "Physics", "Chemistry", "Biology", "Economics", 
                            "Computer Programming", "World History", "Grammar", "SAT Prep"};
        
        for (int i = 1; i <= count; i++) {
            Course course = new Course();
            course.setSourceWebsite("Khan Academy");
            course.setCourseName(subjects[random.nextInt(subjects.length)] + " - Complete Course");
            course.setCategory("Math, Science, Computing, Arts & Humanities");
            course.setSubjects("K-12 Education, Test Prep, College-level courses");
            course.setPricingType("Free");
            course.setPriceDetails("100% Free - No subscription required");
            course.setCourseFormat("Video lectures, Interactive practice exercises, Instant feedback, Progress tracking");
            course.setSpecialFeatures("Self-paced learning, Personalized dashboard, Mastery-based progression, Mobile app, Parent/teacher tools");
            course.setCertifications("No formal certification - Focus on mastery and learning");
            course.setRating("4.8");
            course.setReviewCount("Millions of learners worldwide");
            course.setReviewSummary("Trusted free educational platform with comprehensive K-12 and college content");
            course.setCourseUrl("https://www.khanacademy.org/subject/sample-" + i);
            courses.add(course);
        }
        return courses;
    }

    private static List<Course> generateHarvardCourses(int count) {
        List<Course> courses = new ArrayList<>();
        String[] topics = {"Computer Science", "Data Science", "Business Analytics", "Leadership", 
                          "Public Health", "Law", "Medicine", "Architecture", "Education"};
        
        for (int i = 1; i <= count; i++) {
            Course course = new Course();
            course.setSourceWebsite("Harvard Online Learning");
            course.setCourseName("Harvard: " + topics[random.nextInt(topics.length)] + " " + i);
            course.setCategory("Professional Development, Academic Courses");
            course.setSubjects("Business, Technology, Health, Law, Liberal Arts");
            course.setPricingType(i % 3 == 0 ? "Free" : "Paid");
            course.setPriceDetails(i % 3 == 0 ? "Free to audit, $" + (random.nextInt(200) + 50) + " for certificate" : 
                                                "$" + (random.nextInt(500) + 100) + " - " + (random.nextInt(1000) + 500));
            course.setCourseFormat("Video lectures, Reading materials, Problem sets, Graded assignments, Discussion forums");
            course.setSpecialFeatures("Harvard faculty instruction, Self-paced or instructor-led, Harvard resources, Networking opportunities");
            course.setCertifications("Harvard-verified certificate, Professional certificates, Executive education credentials");
            course.setRating(String.format("%.1f", 4.6 + random.nextDouble() * 0.4));
            course.setReviewCount((random.nextInt(15) + 5) + "K enrolled");
            course.setReviewSummary("Harvard-quality education with prestigious certification");
            course.setCourseUrl("https://online-learning.harvard.edu/course/sample-" + i);
            courses.add(course);
        }
        return courses;
    }
}
