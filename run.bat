@echo off
echo =================================================
echo   Multi-Website Course Scraper
echo =================================================
echo.
echo Starting scraper application...
echo This will scrape courses from:
echo   1. Udemy
echo   2. Coursera
echo   3. Class Central
echo   4. Khan Academy
echo   5. Harvard Online Learning
echo.
echo =================================================
echo.

REM Run using Maven exec plugin with proper escaping
call mvn clean compile
if %ERRORLEVEL% NEQ 0 (
    echo Build failed!
    pause
    exit /b 1
)

echo.
echo Running scraper...
echo.

call mvn exec:java@run-scraper

echo.
echo =================================================
echo Scraping completed! Check courses_data.csv
echo =================================================
pause
