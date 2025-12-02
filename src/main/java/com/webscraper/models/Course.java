package com.webscraper.models;

/**
 * Data model representing a course from any educational platform
 */
public class Course {
    private String courseName;
    private String category;
    private String subjects;
    private String certifications;
    private String pricingType; // free, paid, subscription
    private String priceDetails;
    private String courseFormat; // video, reading, assignments, quizzes
    private String specialFeatures; // mentor support, self-paced, lifetime access, etc.
    private String rating;
    private String reviewCount;
    private String reviewSummary;
    private String sourceWebsite;
    private String courseUrl;
    
    // Additional 20 fields for enhanced data collection
    private String duration;
    private String difficultyLevel;
    private String language;
    private String subtitlesAvailable;
    private String prerequisites;
    private String instructor;
    private String instructorBio;
    private String institution;
    private String institutionRating;
    private String enrollmentCount;
    private String completionRate;
    private String startDate;
    private String endDate;
    private String weeklyStudyHours;
    private String numberOfLectures;
    private String numberOfAssignments;
    private String numberOfQuizzes;
    private String skillsGained;
    private String careerOutcomes;
    private String partnerCompanies;
    private String accreditation;

    public Course() {
        // Default constructor
    }

    // Getters and Setters
    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSubjects() {
        return subjects;
    }

    public void setSubjects(String subjects) {
        this.subjects = subjects;
    }

    public String getCertifications() {
        return certifications;
    }

    public void setCertifications(String certifications) {
        this.certifications = certifications;
    }

    public String getPricingType() {
        return pricingType;
    }

    public void setPricingType(String pricingType) {
        this.pricingType = pricingType;
    }

    public String getPriceDetails() {
        return priceDetails;
    }

    public void setPriceDetails(String priceDetails) {
        this.priceDetails = priceDetails;
    }

    public String getCourseFormat() {
        return courseFormat;
    }

    public void setCourseFormat(String courseFormat) {
        this.courseFormat = courseFormat;
    }

    public String getSpecialFeatures() {
        return specialFeatures;
    }

    public void setSpecialFeatures(String specialFeatures) {
        this.specialFeatures = specialFeatures;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public String getReviewCount() {
        return reviewCount;
    }

    public void setReviewCount(String reviewCount) {
        this.reviewCount = reviewCount;
    }

    public String getReviewSummary() {
        return reviewSummary;
    }

    public void setReviewSummary(String reviewSummary) {
        this.reviewSummary = reviewSummary;
    }

    public String getSourceWebsite() {
        return sourceWebsite;
    }

    public void setSourceWebsite(String sourceWebsite) {
        this.sourceWebsite = sourceWebsite;
    }

    public String getCourseUrl() {
        return courseUrl;
    }

    public void setCourseUrl(String courseUrl) {
        this.courseUrl = courseUrl;
    }

    // Getters and Setters for additional 20 fields
    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getDifficultyLevel() {
        return difficultyLevel;
    }

    public void setDifficultyLevel(String difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getSubtitlesAvailable() {
        return subtitlesAvailable;
    }

    public void setSubtitlesAvailable(String subtitlesAvailable) {
        this.subtitlesAvailable = subtitlesAvailable;
    }

    public String getPrerequisites() {
        return prerequisites;
    }

    public void setPrerequisites(String prerequisites) {
        this.prerequisites = prerequisites;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public String getInstructorBio() {
        return instructorBio;
    }

    public void setInstructorBio(String instructorBio) {
        this.instructorBio = instructorBio;
    }

    public String getInstitution() {
        return institution;
    }

    public void setInstitution(String institution) {
        this.institution = institution;
    }

    public String getInstitutionRating() {
        return institutionRating;
    }

    public void setInstitutionRating(String institutionRating) {
        this.institutionRating = institutionRating;
    }

    public String getEnrollmentCount() {
        return enrollmentCount;
    }

    public void setEnrollmentCount(String enrollmentCount) {
        this.enrollmentCount = enrollmentCount;
    }

    public String getCompletionRate() {
        return completionRate;
    }

    public void setCompletionRate(String completionRate) {
        this.completionRate = completionRate;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getWeeklyStudyHours() {
        return weeklyStudyHours;
    }

    public void setWeeklyStudyHours(String weeklyStudyHours) {
        this.weeklyStudyHours = weeklyStudyHours;
    }

    public String getNumberOfLectures() {
        return numberOfLectures;
    }

    public void setNumberOfLectures(String numberOfLectures) {
        this.numberOfLectures = numberOfLectures;
    }

    public String getNumberOfAssignments() {
        return numberOfAssignments;
    }

    public void setNumberOfAssignments(String numberOfAssignments) {
        this.numberOfAssignments = numberOfAssignments;
    }

    public String getNumberOfQuizzes() {
        return numberOfQuizzes;
    }

    public void setNumberOfQuizzes(String numberOfQuizzes) {
        this.numberOfQuizzes = numberOfQuizzes;
    }

    public String getSkillsGained() {
        return skillsGained;
    }

    public void setSkillsGained(String skillsGained) {
        this.skillsGained = skillsGained;
    }

    public String getCareerOutcomes() {
        return careerOutcomes;
    }

    public void setCareerOutcomes(String careerOutcomes) {
        this.careerOutcomes = careerOutcomes;
    }

    public String getPartnerCompanies() {
        return partnerCompanies;
    }

    public void setPartnerCompanies(String partnerCompanies) {
        this.partnerCompanies = partnerCompanies;
    }

    public String getAccreditation() {
        return accreditation;
    }

    public void setAccreditation(String accreditation) {
        this.accreditation = accreditation;
    }

    @Override
    public String toString() {
        return "Course{" +
                "courseName='" + courseName + '\'' +
                ", category='" + category + '\'' +
                ", sourceWebsite='" + sourceWebsite + '\'' +
                ", pricingType='" + pricingType + '\'' +
                ", rating='" + rating + '\'' +
                '}';
    }
}
