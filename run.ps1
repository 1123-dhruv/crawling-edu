# Run Script for Course Scraper
# This script starts the scraper application

Write-Host "=================================================" -ForegroundColor Cyan
Write-Host "  Multi-Website Course Scraper" -ForegroundColor Cyan
Write-Host "=================================================" -ForegroundColor Cyan

# Check if Docker is running
Write-Host "`nChecking Docker status..." -ForegroundColor Yellow
try {
    docker ps | Out-Null
    Write-Host "✓ Docker is running" -ForegroundColor Green
}
catch {
    Write-Host "✗ Docker is not running. Please start Docker Desktop." -ForegroundColor Red
    exit 1
}

# Check if Selenium Hub is running
Write-Host "`nChecking Selenium Grid..." -ForegroundColor Yellow
try {
    $response = Invoke-WebRequest -Uri "http://localhost:4444/status" -UseBasicParsing -TimeoutSec 5
    Write-Host "✓ Selenium Grid is ready at http://localhost:4444" -ForegroundColor Green
}
catch {
    Write-Host "✗ Selenium Grid not found. Starting Selenium containers..." -ForegroundColor Yellow
    
    # Start Selenium Hub
    docker run -d -p 4444:4444 -p 4442:4442 -p 4443:4443 --name selenium-hub selenium/hub:4.15.0
    
    # Start Chrome node
    docker run -d --link selenium-hub:hub -e SE_EVENT_BUS_HOST=selenium-hub -e SE_EVENT_BUS_PUBLISH_PORT=4442 -e SE_EVENT_BUS_SUBSCRIBE_PORT=4443 --shm-size="2g" --name selenium-chrome selenium/node-chrome:4.15.0
    
    Write-Host "Waiting for Selenium Grid to start (15 seconds)..." -ForegroundColor Yellow
    Start-Sleep -Seconds 15
    Write-Host "✓ Selenium Grid started" -ForegroundColor Green
}

# Compile and run the application
Write-Host "`nCompiling and running the scraper..." -ForegroundColor Yellow
Write-Host "This may take several minutes..." -ForegroundColor Yellow
Write-Host "=================================================" -ForegroundColor Cyan

mvn clean compile exec:java -Dexec.mainClass="com.webscraper.Main"

Write-Host "`n=================================================" -ForegroundColor Cyan
Write-Host "Scraping completed! Check output.csv" -ForegroundColor Green
Write-Host "=================================================" -ForegroundColor Cyan
