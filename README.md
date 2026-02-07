# OrangeHRM Automation Framework

## Overview
This is a comprehensive Selenium WebDriver automation framework for testing the OrangeHRM application using Page Object Model (POM) design pattern, Maven, and TestNG.

## Framework Features
- **Page Object Model (POM)** - Clean separation of test logic and page elements
- **Maven** - Dependency management and build automation
- **TestNG** - Test execution and assertions
- **Extent Reports** - Beautiful HTML test reports
- **Log4j** - Logging framework for debugging
- **WebDriverManager** - Automatic browser driver management
- **Screenshot Capture** - Automatic screenshots on test failures
- **Configuration Management** - Externalized test configurations
- **Multi-browser Support** - Chrome, Firefox, and Edge

## Project Structure
```
Radhika/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── orangehrm/
│   │               ├── base/          # Base classes
│   │               │   └── BasePage.java
│   │               ├── pages/         # Page Object classes
│   │               │   ├── LoginPage.java
│   │               │   ├── DashboardPage.java
│   │               │   ├── AdminPage.java
│   │               │   ├── PIMPage.java
│   │               │   ├── LeavePage.java
│   │               │   ├── MyInfoPage.java
│   │               │   └── RecruitmentPage.java
│   │               ├── utils/         # Utility classes
│   │               │   ├── ConfigReader.java
│   │               │   ├── DriverFactory.java
│   │               │   ├── ElementUtils.java
│   │               │   └── ExtentReportManager.java
│   │               └── listeners/     # TestNG listeners
│   │                   └── TestListener.java
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── orangehrm/
│       │           ├── base/          # Base test class
│       │           │   └── BaseTest.java
│       │           └── tests/         # Test classes
│       │               ├── LoginTest.java
│       │               ├── DashboardTest.java
│       │               ├── AdminTest.java
│       │               ├── PIMTest.java
│       │               ├── LeaveTest.java
│       │               ├── MyInfoTest.java
│       │               └── RecruitmentTest.java
│       └── resources/
│           ├── config/
│           │   └── config.properties  # Configuration file
│           ├── testdata/              # Test data files
│           └── log4j2.xml             # Logging configuration
├── pom.xml                            # Maven configuration
├── testng.xml                         # Full TestNG suite
├── testng-smoke.xml                   # Smoke test suite
├── testng-regression.xml              # Regression test suite
└── README.md

```

## Prerequisites
- Java JDK 11 or higher
- Maven 3.6 or higher
- Chrome/Firefox/Edge browser

## Installation and Setup

### 1. Clone the Repository
```bash
git clone https://github.com/boyallaradhika/orange_HRM_framework.git
cd orange_HRM_framework
```

### 2. Install Dependencies
```bash
mvn clean install -DskipTests
```

### 3. Configure Test Settings
Edit `src/test/resources/config/config.properties` to customize:
- Browser type (chrome/firefox/edge)
- Application URL
- Wait timeouts
- Test credentials

## Running Tests

### Run all tests
```bash
mvn clean test
```

### Run specific test suite
```bash
# Run full regression suite
mvn clean test -DsuiteXmlFile=testng.xml

# Run smoke tests only
mvn clean test -DsuiteXmlFile=testng-smoke.xml

# Run regression tests with parallel execution
mvn clean test -DsuiteXmlFile=testng-regression.xml
```

### Run tests in headless mode
Update `config.properties`:
```properties
headless=true
```

### Run specific test class
```bash
mvn test -Dtest=LoginTest
mvn test -Dtest=AdminTest
mvn test -Dtest=PIMTest
```

### Run specific test method
```bash
mvn test -Dtest=LoginTest#testLoginWithValidCredentials
```

## Test Reports

### Extent Reports
After test execution, find the HTML report at:
```
test-output/extent-reports/OrangeHRM-Test-Report.html
```

### TestNG Reports
Default TestNG reports are available at:
```
test-output/index.html
```

### Screenshots
Failed test screenshots are saved in:
```
screenshots/
```

## Test Cases Included

### Login Tests (5 test cases)
- ✅ Login with valid credentials
- ✅ Login with invalid credentials
- ✅ Login with empty username
- ✅ Login with empty password
- ✅ Logout functionality

### Dashboard Tests (5 test cases)
- ✅ Dashboard display verification
- ✅ Menu items display
- ✅ Navigation to Admin menu
- ✅ Navigation to PIM menu
- ✅ Navigation to My Info menu

### Admin Module Tests (5 test cases)
- ✅ Admin page display verification
- ✅ User records display
- ✅ Search user by username
- ✅ Reset button functionality
- ✅ Add button display

### PIM Module Tests (5 test cases)
- ✅ PIM page display verification
- ✅ Employee records display
- ✅ Add Employee tab navigation
- ✅ Employee List tab navigation
- ✅ Reset button functionality

### Leave Module Tests (5 test cases)
- ✅ Leave page display verification
- ✅ Apply tab navigation
- ✅ My Leave tab navigation
- ✅ Leave List tab navigation
- ✅ Assign Leave tab navigation

### My Info Tests (6 test cases)
- ✅ My Info page display verification
- ✅ Personal details display
- ✅ Contact Details tab navigation
- ✅ Emergency Contacts tab navigation
- ✅ Job tab navigation
- ✅ Qualifications tab navigation

### Recruitment Module Tests (5 test cases)
- ✅ Recruitment page display verification
- ✅ Candidates tab navigation
- ✅ Vacancies tab navigation
- ✅ Candidate records display
- ✅ Reset button functionality

**Total: 36 automated test cases covering 7 major modules**

## Configuration

### Browser Configuration
Supported browsers: Chrome, Firefox, Edge

Change browser in `config.properties`:
```properties
browser=chrome
```

### Timeouts
```properties
implicit.wait=10
explicit.wait=20
page.load.timeout=30
```

## Extending the Framework

### Adding New Page Objects
1. Create a new class in `src/main/java/com/orangehrm/pages/`
2. Extend `BasePage`
3. Define page elements using `@FindBy` annotations
4. Implement page actions

### Adding New Tests
1. Create a new test class in `src/test/java/com/orangehrm/tests/`
2. Extend `BaseTest`
3. Write test methods with `@Test` annotation
4. Update `testng.xml` to include the new test class

## Continuous Integration
This framework is ready for CI/CD integration with:
- Jenkins
- GitHub Actions
- GitLab CI
- Azure DevOps

## Technologies Used
- **Java** - Programming language
- **Selenium WebDriver 4.18.1** - Browser automation
- **TestNG 7.9.0** - Testing framework
- **Maven** - Build and dependency management
- **Extent Reports 5.1.1** - Reporting
- **Log4j 2.23.0** - Logging
- **WebDriverManager 5.6.4** - Driver management
- **Apache POI 5.2.5** - Excel operations

## Best Practices Implemented
- ✅ Page Object Model design pattern
- ✅ Separation of concerns
- ✅ Reusable utility methods
- ✅ Centralized configuration
- ✅ Proper logging
- ✅ Screenshot on failure
- ✅ Clean code structure
- ✅ Proper exception handling

## Troubleshooting

### Browser driver issues
- WebDriverManager automatically downloads the required drivers
- Ensure you have an active internet connection

### Test failures
- Check the extent report for detailed error messages
- Review screenshots in the `screenshots/` folder
- Check logs in `logs/application.log`

## Author
Radhika Boyalla

## License
This project is open source and available for educational purposes.

## Contact
For questions or suggestions, please create an issue in the GitHub repository.
```

