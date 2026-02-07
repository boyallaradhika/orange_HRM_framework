# Jenkins Integration Guide for OrangeHRM Automation Framework

## Prerequisites

- ✅ Jenkins installed and running
- ✅ Java JDK 11+ installed
- ✅ Maven installed
- ✅ Git installed
- ✅ Code pushed to GitHub

---

## Part 1: Jenkins Installation (If Not Already Installed)

### macOS Installation:

```bash
# Install Jenkins using Homebrew
brew install jenkins-lts

# Start Jenkins
brew services start jenkins-lts

# Access Jenkins
# Open browser: http://localhost:8080
```

### Get Initial Admin Password:
```bash
cat /Users/Radha/.jenkins/secrets/initialAdminPassword
```

---

## Part 2: Jenkins Initial Setup

1. **Unlock Jenkins**
   - Paste the initial admin password
   - Click "Continue"

2. **Install Plugins**
   - Select "Install suggested plugins"
   - Wait for installation to complete

3. **Create Admin User**
   - Fill in your details
   - Click "Save and Continue"

4. **Jenkins URL**
   - Keep default: http://localhost:8080
   - Click "Save and Finish"

---

## Part 3: Install Required Jenkins Plugins

### Go to: Manage Jenkins → Manage Plugins → Available

Install these plugins:
1. ✅ **Git Plugin** (usually pre-installed)
2. ✅ **Maven Integration Plugin**
3. ✅ **GitHub Plugin**
4. ✅ **TestNG Results Plugin**
5. ✅ **HTML Publisher Plugin** (for Extent Reports)
6. ✅ **Email Extension Plugin** (for notifications)
7. ✅ **Pipeline** (for advanced pipelines)

**Installation Steps:**
- Search for each plugin
- Check the box
- Click "Install without restart"
- Wait for all to install

---

## Part 4: Configure Jenkins Tools

### A. Configure JDK

1. Go to: **Manage Jenkins → Global Tool Configuration**
2. Scroll to **JDK**
3. Click "Add JDK"
   - Name: `JDK-11`
   - Uncheck "Install automatically"
   - JAVA_HOME: `/Library/Java/JavaVirtualMachines/jdk-11.jdk/Contents/Home`
   - (Find your Java path: `which java` or `/usr/libexec/java_home`)

### B. Configure Maven

1. Scroll to **Maven**
2. Click "Add Maven"
   - Name: `Maven-3`
   - Version: Select latest (e.g., 3.9.6)
   - Check "Install automatically"
   - OR uncheck and provide path: `which mvn` output

### C. Configure Git

1. Scroll to **Git**
2. Usually auto-detected
3. If not, add path: `/usr/bin/git`

Click "Save"

---

## Part 5: Create Jenkins Job (Freestyle Project)

### Step 1: Create New Job

1. Click "New Item" (left sidebar)
2. Enter name: `OrangeHRM-Automation-Tests`
3. Select "Freestyle project"
4. Click "OK"

### Step 2: Configure Source Code Management

1. **Select**: Git
2. **Repository URL**: `https://github.com/boyallaradhika/orange_HRM_framework.git`
3. **Credentials**: 
   - Click "Add" → Jenkins
   - Kind: Username with password
   - Username: `boyallaradhika`
   - Password: Your GitHub Personal Access Token
   - ID: `github-token`
   - Description: GitHub Token
   - Click "Add"
   - Select the credential from dropdown
4. **Branch**: `*/main`

### Step 3: Build Triggers

Choose one or more:
- ✅ **Poll SCM**: `H/15 * * * *` (check every 15 minutes)
- ✅ **GitHub hook trigger** (for automatic builds on push)
- ✅ **Build periodically**: `H 2 * * *` (daily at 2 AM)

### Step 4: Build Environment

- ✅ Check "Delete workspace before build starts" (optional, for clean builds)

### Step 5: Build Steps

Click "Add build step" → "Invoke top-level Maven targets"
- **Maven Version**: Maven-3
- **Goals**: `clean test`
- **Advanced** → POM: `pom.xml`

### Step 6: Post-build Actions

#### A. Publish TestNG Results
- Click "Add post-build action" → "Publish TestNG Results"
- TestNG XML report pattern: `**/testng-results.xml`

#### B. Publish HTML Reports (Extent Reports)
- Click "Add post-build action" → "Publish HTML reports"
- HTML directory to archive: `test-output/extent-reports`
- Index page: `OrangeHRM-Test-Report.html`
- Report title: `Extent Test Report`
- Keep past HTML reports: Check

#### C. Archive Artifacts
- Click "Add post-build action" → "Archive the artifacts"
- Files to archive: `test-output/**/*,screenshots/**/*`

#### D. Email Notification (Optional)
- Click "Add post-build action" → "E-mail Notification"
- Recipients: your-email@example.com

Click "Save"

---

## Part 6: Run the Job

1. Click "Build Now"
2. Watch the build in "Build History"
3. Click on build number → "Console Output" to see logs
4. After completion, view:
   - TestNG Results
   - HTML Report (Extent Report)
   - Screenshots (if any failures)

---

## Part 7: Advanced - Jenkins Pipeline (Jenkinsfile)

For more advanced CI/CD, use a Pipeline approach.

I've created a `Jenkinsfile` in your project root. To use it:

1. Create new item: "OrangeHRM-Pipeline"
2. Select "Pipeline"
3. Under Pipeline:
   - Definition: "Pipeline script from SCM"
   - SCM: Git
   - Repository URL: Your GitHub URL
   - Credentials: Your GitHub token
   - Branch: */main
   - Script Path: `Jenkinsfile`
4. Save and Build

---

## Part 8: GitHub Webhook Setup (Auto-trigger on Push)

### In GitHub:

1. Go to your repository: https://github.com/boyallaradhika/orange_HRM_framework
2. Settings → Webhooks → Add webhook
3. **Payload URL**: `http://YOUR_JENKINS_URL:8080/github-webhook/`
   - Example: `http://192.168.1.100:8080/github-webhook/`
4. **Content type**: application/json
5. **Which events**: Just the push event
6. **Active**: ✅ Check
7. Click "Add webhook"

### In Jenkins Job:

1. Edit your job
2. Build Triggers → Check "GitHub hook trigger for GITScm polling"
3. Save

Now every push to GitHub will automatically trigger Jenkins build!

---

## Part 9: View Reports in Jenkins

### After Build Completes:

1. **Console Output**: Click build number → Console Output
2. **TestNG Report**: Click build → TestNG Results
3. **Extent Report**: Click build → HTML Report → Extent Test Report
4. **Screenshots**: Click build → Artifacts → screenshots

---

## Part 10: Multiple Test Suites in Jenkins

### Create Separate Jobs:

1. **Smoke Tests Job**
   - Goals: `clean test -DsuiteXmlFile=testng-smoke.xml`
   - Run: Every commit

2. **Regression Tests Job**
   - Goals: `clean test -DsuiteXmlFile=testng-regression.xml`
   - Run: Nightly

3. **Full Test Suite Job**
   - Goals: `clean test`
   - Run: Weekly

---

## Troubleshooting

### Issue: Maven not found
**Solution**: 
- Go to Manage Jenkins → Global Tool Configuration
- Configure Maven properly

### Issue: Tests fail in Jenkins but pass locally
**Solution**:
- Check browser compatibility
- Add headless mode in config.properties: `headless=true`
- Check file paths are relative, not absolute

### Issue: HTML Report not showing
**Solution**:
- Go to Manage Jenkins → Script Console
- Run: `System.setProperty("hudson.model.DirectoryBrowserSupport.CSP", "")`
- Restart Jenkins

### Issue: GitHub webhook not working
**Solution**:
- Make sure Jenkins is accessible from internet (use ngrok for local testing)
- Check webhook delivery in GitHub settings

---

## Jenkins Configuration Files Location

- **Jenkins Home**: `/Users/Radha/.jenkins/`
- **Jobs**: `/Users/Radha/.jenkins/jobs/`
- **Workspace**: `/Users/Radha/.jenkins/workspace/OrangeHRM-Automation-Tests/`

---

## Best Practices

1. ✅ **Use Pipeline** for complex workflows
2. ✅ **Run tests in headless mode** on Jenkins
3. ✅ **Archive reports** for later review
4. ✅ **Set up email notifications** for failures
5. ✅ **Use separate jobs** for smoke vs regression
6. ✅ **Schedule nightly regression runs**
7. ✅ **Keep build history** for trend analysis
8. ✅ **Use parameters** for flexible test execution

---

## Next Steps

1. ✅ Push code to GitHub
2. ✅ Install and configure Jenkins
3. ✅ Create Jenkins job
4. ✅ Run first build
5. ✅ Set up webhooks
6. ✅ Configure email notifications
7. ✅ Create pipeline (advanced)

---

## Sample Jenkins Dashboard View

After setup, you'll see:
- ✅ Build status (Success/Failure)
- ✅ Test results trend
- ✅ Code coverage (if configured)
- ✅ Test duration graph
- ✅ Quick access to reports

---

**Need Help?**
- Jenkins Documentation: https://www.jenkins.io/doc/
- TestNG Plugin: https://plugins.jenkins.io/testng-plugin/
- HTML Publisher: https://plugins.jenkins.io/htmlpublisher/

