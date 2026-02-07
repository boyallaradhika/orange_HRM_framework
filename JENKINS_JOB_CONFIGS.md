# Jenkins Job Configuration Examples

## 1. Freestyle Job - Smoke Tests

**Job Name**: OrangeHRM-Smoke-Tests

**Configuration:**
```
Source Code Management:
  Git Repository: https://github.com/boyallaradhika/orange_HRM_framework.git
  Branch: */main

Build Triggers:
  ✅ GitHub hook trigger for GITScm polling
  ✅ Build periodically: H 8,12,16 * * * (3 times daily)

Build:
  Maven Goals: clean test -DsuiteXmlFile=testng-smoke.xml

Post-build Actions:
  - Publish TestNG Results: **/testng-results.xml
  - Publish HTML Reports: test-output/extent-reports/OrangeHRM-Test-Report.html
  - Archive Artifacts: screenshots/**/*
```

---

## 2. Freestyle Job - Nightly Regression

**Job Name**: OrangeHRM-Nightly-Regression

**Configuration:**
```
Source Code Management:
  Git Repository: https://github.com/boyallaradhika/orange_HRM_framework.git
  Branch: */main

Build Triggers:
  ✅ Build periodically: H 2 * * * (Daily at 2 AM)

Build Environment:
  ✅ Delete workspace before build starts

Build:
  Maven Goals: clean test -DsuiteXmlFile=testng-regression.xml

Post-build Actions:
  - Publish TestNG Results: **/testng-results.xml
  - Publish HTML Reports: test-output/extent-reports/OrangeHRM-Test-Report.html
  - Archive Artifacts: test-output/**/*,screenshots/**/*
  - E-mail Notification: your-email@example.com
```

---

## 3. Parameterized Job - Flexible Testing

**Job Name**: OrangeHRM-Parameterized-Tests

**This project is parameterized:**

**Parameters:**
```
1. Choice Parameter:
   Name: TEST_SUITE
   Choices:
     testng-smoke.xml
     testng-regression.xml
     testng.xml
   
2. Choice Parameter:
   Name: BROWSER
   Choices:
     chrome
     firefox
     edge
     
3. Boolean Parameter:
   Name: HEADLESS
   Default: true
   Description: Run in headless mode?
```

**Build:**
```bash
# Update config before test
sed -i '' "s/browser=.*/browser=${BROWSER}/" src/test/resources/config/config.properties
sed -i '' "s/headless=.*/headless=${HEADLESS}/" src/test/resources/config/config.properties

# Run tests
mvn clean test -DsuiteXmlFile=${TEST_SUITE}
```

---

## 4. Multi-configuration Job (Matrix Build)

**Job Name**: OrangeHRM-Matrix-Tests

**Configuration Matrix:**
```
Axes:
  Browser: chrome, firefox
  Suite: testng-smoke.xml, testng-regression.xml

Build:
  Maven Goals: clean test -DsuiteXmlFile=${Suite} -Dbrowser=${Browser}
```

This creates 4 combinations:
- chrome + smoke
- chrome + regression  
- firefox + smoke
- firefox + regression

---

## 5. Pipeline Job Configuration

**Job Name**: OrangeHRM-Pipeline

**Type**: Pipeline

**Pipeline Definition**: Pipeline script from SCM

**SCM Configuration:**
```
Git:
  Repository URL: https://github.com/boyallaradhika/orange_HRM_framework.git
  Credentials: GitHub Token
  Branch: */main
  Script Path: Jenkinsfile
```

**Build Triggers:**
```
✅ GitHub hook trigger for GITScm polling
✅ Build periodically: H 0 * * 1 (Weekly on Monday)
```

---

## 6. Sequential Jobs - Build Pipeline

**Create these jobs in sequence:**

### Job 1: Build-and-Unit-Tests
```
Maven Goals: clean compile
Success → Trigger: Smoke-Tests
```

### Job 2: Smoke-Tests
```
Maven Goals: clean test -DsuiteXmlFile=testng-smoke.xml
Success → Trigger: Regression-Tests
```

### Job 3: Regression-Tests
```
Maven Goals: clean test -DsuiteXmlFile=testng-regression.xml
Success → Trigger: Deploy-Reports
```

---

## 7. Email Notification Templates

### Success Email:
```
Subject: ✅ OrangeHRM Tests PASSED - Build #${BUILD_NUMBER}

Body:
All tests passed successfully!

Job: ${JOB_NAME}
Build: ${BUILD_NUMBER}
Duration: ${BUILD_DURATION}

View Report: ${BUILD_URL}Extent_20Test_20Report/

Test Results:
  Total: ${TEST_COUNTS,var="total"}
  Passed: ${TEST_COUNTS,var="pass"}
  Failed: ${TEST_COUNTS,var="fail"}
  Skipped: ${TEST_COUNTS,var="skip"}
```

### Failure Email:
```
Subject: ❌ OrangeHRM Tests FAILED - Build #${BUILD_NUMBER}

Body:
Some tests failed! Please investigate.

Job: ${JOB_NAME}
Build: ${BUILD_NUMBER}

Failed Tests:
${FAILED_TESTS}

Console Output: ${BUILD_URL}console
Screenshots: ${BUILD_URL}artifact/screenshots/
```

---

## 8. Cron Expressions for Scheduling

```
# Every 15 minutes
H/15 * * * *

# Every hour
H * * * *

# Daily at 2 AM
H 2 * * *

# Daily at 8 AM and 6 PM
H 8,18 * * *

# Monday to Friday at 9 AM
H 9 * * 1-5

# Every Sunday at midnight
H 0 * * 0

# First day of month at 3 AM
H 3 1 * *
```

---

## 9. Advanced Pipeline with Stages

See `Jenkinsfile` in project root for complete pipeline example.

**Key Stages:**
1. Checkout - Get code from GitHub
2. Setup - Configure test environment
3. Build - Compile code
4. Test - Run test suite
5. Report - Generate and publish reports
6. Notify - Send email notifications

---

## 10. Jenkins Environment Variables

Useful variables in Jenkins:
```
${BUILD_NUMBER}       - Build number
${BUILD_ID}          - Build ID
${JOB_NAME}          - Job name
${BUILD_URL}         - Build URL
${WORKSPACE}         - Workspace path
${GIT_COMMIT}        - Git commit hash
${GIT_BRANCH}        - Git branch
```

---

## Best Practices

1. ✅ **Use meaningful job names**: OrangeHRM-Smoke-Tests (not Test1)
2. ✅ **Set build retention**: Keep last 10 builds
3. ✅ **Use parameters**: Make jobs flexible
4. ✅ **Archive artifacts**: Screenshots and reports
5. ✅ **Set up notifications**: Email on failure
6. ✅ **Use pipeline**: Better visualization
7. ✅ **Clean workspace**: Start fresh each build
8. ✅ **Use headless mode**: Faster execution
9. ✅ **Schedule wisely**: Don't overload Jenkins
10. ✅ **Monitor trends**: Check test result graphs

---

## Security Best Practices

1. **Store credentials securely**: Use Jenkins Credentials
2. **Use GitHub tokens**: Not passwords
3. **Restrict job access**: Use role-based access
4. **Secure Jenkins**: Enable security, HTTPS
5. **Regular updates**: Keep Jenkins and plugins updated

---

## Monitoring and Metrics

Track these in Jenkins:
- ✅ Test pass/fail trends
- ✅ Build duration over time
- ✅ Test execution time
- ✅ Failure patterns
- ✅ Coverage trends (if configured)

---

All job configurations can be exported as XML or defined in Jenkinsfile for version control.

