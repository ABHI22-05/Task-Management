# Build and Run Script for Task Management API

## Prerequisites Check
Write-Host "Checking prerequisites..." -ForegroundColor Cyan

# Check Java
try {
    $javaVersion = java -version 2>&1 | Select-String "version"
    Write-Host "✓ Java found: $javaVersion" -ForegroundColor Green
}
catch {
    Write-Host "✗ Java not found. Please install Java 17 or higher." -ForegroundColor Red
    exit 1
}

# Check Maven
$mavenInstalled = Get-Command mvn -ErrorAction SilentlyContinue
if ($mavenInstalled) {
    $mavenVersion = mvn -version | Select-String "Apache Maven"
    Write-Host "✓ Maven found: $mavenVersion" -ForegroundColor Green
    
    Write-Host "`nBuilding project..." -ForegroundColor Cyan
    mvn clean install
    
    if ($LASTEXITCODE -eq 0) {
        Write-Host "`n✓ Build successful!" -ForegroundColor Green
        Write-Host "`nStarting application..." -ForegroundColor Cyan
        mvn spring-boot:run
    }
    else {
        Write-Host "`n✗ Build failed!" -ForegroundColor Red
        exit 1
    }
}
else {
    Write-Host "✗ Maven not found." -ForegroundColor Yellow
    Write-Host "`nPlease install Maven from: https://maven.apache.org/download.cgi" -ForegroundColor Yellow
    Write-Host "Or use an IDE like IntelliJ IDEA or Eclipse to build and run the project." -ForegroundColor Yellow
    exit 1
}
