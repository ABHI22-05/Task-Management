# SETUP_INSTRUCTIONS.md

# Setup Instructions for Task Management API

## Option 1: Using IntelliJ IDEA (Recommended)

### Step 1: Install IntelliJ IDEA
1. Download IntelliJ IDEA Community Edition (free) from: https://www.jetbrains.com/idea/download/
2. Install and launch IntelliJ IDEA

### Step 2: Open Project
1. Click **File** → **Open**
2. Navigate to the `task-management-api` folder
3. Select the folder and click **OK**
4. IntelliJ will automatically detect it as a Maven project and download dependencies

### Step 3: Run the Application
1. Wait for IntelliJ to finish indexing and downloading dependencies
2. Open `TaskManagementApiApplication.java`
3. Click the green play button next to the `main` method
4. The application will start on `http://localhost:8080`

### Step 4: Run Tests
1. Right-click on the `src/test/java` folder
2. Select **Run 'All Tests'**
3. View test results in the test runner window

## Option 2: Using Eclipse

### Step 1: Install Eclipse
1. Download Eclipse IDE for Java Developers from: https://www.eclipse.org/downloads/
2. Install and launch Eclipse

### Step 2: Import Project
1. Click **File** → **Import**
2. Select **Maven** → **Existing Maven Projects**
3. Click **Next**
4. Browse to the `task-management-api` folder
5. Click **Finish**

### Step 3: Run the Application
1. Wait for Eclipse to download dependencies
2. Right-click on the project
3. Select **Run As** → **Spring Boot App**

### Step 4: Run Tests
1. Right-click on the project
2. Select **Run As** → **JUnit Test**

## Option 3: Using VS Code

### Step 1: Install VS Code and Extensions
1. Download VS Code from: https://code.visualstudio.com/
2. Install the following extensions:
   - **Extension Pack for Java** (by Microsoft)
   - **Spring Boot Extension Pack** (by VMware)
   - **Maven for Java** (by Microsoft)

### Step 2: Open Project
1. Open VS Code
2. Click **File** → **Open Folder**
3. Select the `task-management-api` folder

### Step 3: Install Java and Maven
If not already installed:
- **Java 17**: Download from https://adoptium.net/
- **Maven**: Download from https://maven.apache.org/download.cgi

### Step 4: Run the Application
1. Open the Command Palette (Ctrl+Shift+P or Cmd+Shift+P)
2. Type "Spring Boot Dashboard"
3. Click on the play button next to the application

## Option 4: Using Command Line (Requires Maven)

### Prerequisites
1. **Java 17 or higher**: https://adoptium.net/
2. **Maven 3.6 or higher**: https://maven.apache.org/download.cgi

### Verify Installation
```bash
java -version
mvn -version
```

### Build and Run
```bash
# Navigate to project directory
cd task-management-api

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

### Run Tests
```bash
mvn test
```

## Verifying the Application is Running

Once the application starts, you should see:
```
==============================================
Task Management API is running!
API Base URL: http://localhost:8080/api/tasks
H2 Console: http://localhost:8080/h2-console
==============================================
```

### Test the API
Open a browser or use curl:
```bash
# Get all tasks
curl http://localhost:8080/api/tasks

# Create a task
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title": "Test Task", "priority": "HIGH"}'
```

### Access H2 Database Console
1. Open browser: http://localhost:8080/h2-console
2. Use these credentials:
   - JDBC URL: `jdbc:h2:mem:taskdb`
   - Username: `sa`
   - Password: (leave blank)

## Troubleshooting

### Issue: "mvn command not found"
**Solution**: Install Maven or use an IDE (IntelliJ/Eclipse) which has Maven built-in.

### Issue: "Java version mismatch"
**Solution**: Ensure Java 17 or higher is installed and set as JAVA_HOME.

### Issue: Port 8080 already in use
**Solution**: 
1. Stop the application using that port, or
2. Change the port in `application.properties`:
   ```properties
   server.port=8081
   ```

### Issue: Dependencies not downloading
**Solution**: 
1. Check internet connection
2. Delete `.m2/repository` folder and rebuild
3. Use IDE's "Reload Maven Project" feature

## Next Steps

1. ✅ Run the application
2. ✅ Test the API endpoints (see `API_TESTING_EXAMPLES.md`)
3. ✅ Run the test suite
4. ✅ Explore the H2 console
5. ✅ Review the code and documentation

## Additional Resources

- **Spring Boot Documentation**: https://spring.boot.io/docs
- **Spring Data JPA**: https://spring.io/projects/spring-data-jpa
- **H2 Database**: https://www.h2database.com/

---

**Need Help?** Refer to the main `README.md` for more information.
