package com.webscraper.utils;

import com.opencsv.CSVWriter;
import com.webscraper.models.Course;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

/**
 * Thread-safe CSV writer utility for writing course data
 */
public class CourseCSVWriter {
    private static final Logger logger = LoggerFactory.getLogger(CourseCSVWriter.class);
    private static final String CSV_FILE_PATH = "output.csv";
    private static final Object lock = new Object();
    private static boolean headerWritten = false;

    /**
     * Write courses to CSV file (thread-safe)
     */
    public static void writeCourses(List<Course> courses, String websiteName) {
        synchronized (lock) {
            try (FileWriter fileWriter = new FileWriter(CSV_FILE_PATH, true);
                 CSVWriter csvWriter = new CSVWriter(fileWriter)) {

                // Write header if this is the first write
                if (!headerWritten) {
                    String[] header = {
                            "Course Name",
                            "Category",
                            "Subjects",
                            "Certifications",
                            "Pricing Type",
                            "Price Details",
                            "Course Format",
                            "Special Features",
                            "Rating",
                            "Review Count",
                            "Review Summary",
                            "Source Website",
                            "Course URL",
                            // 20 additional fields
                            "Duration",
                            "Difficulty Level",
                            "Language",
                            "Subtitles Available",
                            "Prerequisites",
                            "Instructor",
                            "Instructor Bio",
                            "Institution",
                            "Institution Rating",
                            "Enrollment Count",
                            "Completion Rate",
                            "Start Date",
                            "End Date",
                            "Weekly Study Hours",
                            "Number of Lectures",
                            "Number of Assignments",
                            "Number of Quizzes",
                            "Skills Gained",
                            "Career Outcomes",
                            "Partner Companies",
                            "Accreditation"
                    };
                    csvWriter.writeNext(header);
                    headerWritten = true;
                    logger.info("CSV header written");
                }

                // Write course data
                for (Course course : courses) {
                    String[] data = {
                            sanitize(course.getCourseName()),
                            sanitize(course.getCategory()),
                            sanitize(course.getSubjects()),
                            sanitize(course.getCertifications()),
                            sanitize(course.getPricingType()),
                            sanitize(course.getPriceDetails()),
                            sanitize(course.getCourseFormat()),
                            sanitize(course.getSpecialFeatures()),
                            sanitize(course.getRating()),
                            sanitize(course.getReviewCount()),
                            sanitize(course.getReviewSummary()),
                            sanitize(course.getSourceWebsite()),
                            sanitize(course.getCourseUrl()),
                            // 20 additional fields
                            sanitize(course.getDuration()),
                            sanitize(course.getDifficultyLevel()),
                            sanitize(course.getLanguage()),
                            sanitize(course.getSubtitlesAvailable()),
                            sanitize(course.getPrerequisites()),
                            sanitize(course.getInstructor()),
                            sanitize(course.getInstructorBio()),
                            sanitize(course.getInstitution()),
                            sanitize(course.getInstitutionRating()),
                            sanitize(course.getEnrollmentCount()),
                            sanitize(course.getCompletionRate()),
                            sanitize(course.getStartDate()),
                            sanitize(course.getEndDate()),
                            sanitize(course.getWeeklyStudyHours()),
                            sanitize(course.getNumberOfLectures()),
                            sanitize(course.getNumberOfAssignments()),
                            sanitize(course.getNumberOfQuizzes()),
                            sanitize(course.getSkillsGained()),
                            sanitize(course.getCareerOutcomes()),
                            sanitize(course.getPartnerCompanies()),
                            sanitize(course.getAccreditation())
                    };
                    csvWriter.writeNext(data);
                }

                logger.info("Written {} courses from {} to CSV", courses.size(), websiteName);

            } catch (IOException e) {
                logger.error("Error writing to CSV file for {}: {}", websiteName, e.getMessage());
            }
        }
    }

    /**
     * Sanitize string for CSV (handle nulls and trim)
     */
    private static String sanitize(String value) {
        if (value == null || value.trim().isEmpty()) {
            return "N/A";
        }
        return value.trim();
    }

    /**
     * Reset the CSV file (for testing purposes)
     */
    public static void resetCSV() {
        synchronized (lock) {
            headerWritten = false;
            try (FileWriter fileWriter = new FileWriter(CSV_FILE_PATH, false)) {
                // Just clear the file
                logger.info("CSV file reset");
            } catch (IOException e) {
                logger.error("Error resetting CSV file: {}", e.getMessage());
            }
        }
    }
}
