# Quick Start Guide - GitHub & Jenkins Integration

## 🚀 Quick Push to GitHub (3 Steps)

### Method 1: Using the Helper Script (Easiest!)

```bash
cd /Users/Radha/IdeaProjects/Radhika
./push-to-github.sh
```

When prompted for password, use your **Personal Access Token** (not your GitHub password)

### Method 2: Manual Push

```bash
cd /Users/Radha/IdeaProjects/Radhika
git push -u origin main
```
- Username: `boyallaradhika`
- Password: Your Personal Access Token

---

## 📝 Get Personal Access Token (Required!)

1. Go to: https://github.com/settings/tokens
2. Click: **"Generate new token (classic)"**
3. Name: `OrangeHRM Framework`
4. Select scope: ✅ **repo** (check this!)
5. Click: **"Generate token"**
6. **COPY THE TOKEN** (you won't see it again!)
7. Use this token as password when pushing

---

## ✅ Verify Push Success

After pushing, visit:
https://github.com/boyallaradhika/orange_HRM_framework

You should see:
- ✅ All your framework files
- ✅ README.md displayed
- ✅ Green commit checkmark

---

## 🔧 Jenkins Setup (5 Steps)

### Step 1: Install Jenkins (if not installed)

```bash
# Install via Homebrew
brew install jenkins-lts

# Start Jenkins
brew services start jenkins-lts

# Get initial password
cat ~/.jenkins/secrets/initialAdminPassword
```

Open: http://localhost:8080

### Step 2: Complete Initial Setup

1. Paste initial admin password
2. Install suggested plugins
3. Create admin user
4. Start using Jenkins

### Step 3: Install Required Plugins

Go to: **Manage Jenkins** → **Manage Plugins** → **Available**

Search and install:
- Maven Integration
- TestNG Results Plugin
- HTML Publisher Plugin
- GitHub Plugin

### Step 4: Create Jenkins Job

1. Click **"New Item"**
2. Name: `OrangeHRM-Automation`
3. Type: **Freestyle project**
4. Click **OK**

**Configure:**
- Source Code Management: **Git**
  - URL: `https://github.com/boyallaradhika/orange_HRM_framework.git`
  - Credentials: Add your GitHub token
  - Branch: `*/main`

- Build Triggers:
  - ✅ Poll SCM: `H/15 * * * *`

- Build:
  - Add build step: **Invoke top-level Maven targets**
  - Goals: `clean test`

- Post-build Actions:
  - Publish TestNG Results: `**/testng-results.xml`
  - Publish HTML reports: `test-output/extent-reports`
  - Archive artifacts: `test-output/**/*,screenshots/**/*`

5. Click **Save**

### Step 5: Run Your First Build

1. Click **"Build Now"**
2. Watch build in **Build History**
3. Click build number → **Console Output**
4. After completion, view **HTML Report**

---

## 🔄 Advanced: Jenkins Pipeline

### Create Pipeline Job

1. **New Item** → `OrangeHRM-Pipeline` → **Pipeline**
2. Pipeline Definition: **Pipeline script from SCM**
3. SCM: **Git**
4. Repository: `https://github.com/boyallaradhika/orange_HRM_framework.git`
5. Script Path: `Jenkinsfile`
6. **Save** → **Build Now**

---

## 🎯 Quick Test Runs

### Run Different Test Suites in Jenkins

**Smoke Tests:**
```
Goals: clean test -DsuiteXmlFile=testng-smoke.xml
```

**Regression Tests:**
```
Goals: clean test -DsuiteXmlFile=testng-regression.xml
```

**Full Suite:**
```
Goals: clean test
```

---

## 📊 View Reports

After Jenkins build completes:

1. **Console Output**: Build → Console Output
2. **TestNG Results**: Build → TestNG Results  
3. **Extent Report**: Build → HTML Report
4. **Screenshots**: Build → Artifacts → screenshots

---

## 🔔 Setup Auto-Build on GitHub Push

### In GitHub (Webhook):

1. Repository → **Settings** → **Webhooks**
2. **Add webhook**
3. Payload URL: `http://YOUR_IP:8080/github-webhook/`
4. Content type: `application/json`
5. Events: **Just the push event**
6. **Add webhook**

### In Jenkins Job:

1. Configure job
2. Build Triggers → ✅ **GitHub hook trigger for GITScm polling**
3. **Save**

Now every GitHub push triggers automatic Jenkins build! 🎉

---

## 📋 Troubleshooting

### GitHub Push Issues

**Problem**: Authentication failed
**Solution**: Use Personal Access Token, not password

**Problem**: Repository not found
**Solution**: 
```bash
git remote set-url origin https://github.com/boyallaradhika/orange_HRM_framework.git
```

### Jenkins Issues

**Problem**: Tests fail in Jenkins but pass locally
**Solution**: Set headless mode in config.properties
```properties
headless=true
```

**Problem**: HTML Report not displaying
**Solution**: 
```bash
# In Jenkins Script Console (Manage Jenkins → Script Console)
System.setProperty("hudson.model.DirectoryBrowserSupport.CSP", "")
```

---

## 📚 Complete Documentation

- **GitHub Guide**: `GITHUB_PUSH_GUIDE.md`
- **Jenkins Setup**: `JENKINS_SETUP.md`
- **Framework README**: `README.md`

---

## 🎉 Summary Checklist

- [ ] Created Personal Access Token on GitHub
- [ ] Pushed code to GitHub successfully
- [ ] Verified files on GitHub repository
- [ ] Installed Jenkins
- [ ] Installed required Jenkins plugins
- [ ] Created Jenkins job
- [ ] Successfully ran first build
- [ ] Viewed test reports
- [ ] Set up GitHub webhook (optional)
- [ ] Configured email notifications (optional)

---

## 💡 Pro Tips

1. **Always use headless mode in Jenkins**: `headless=true`
2. **Schedule nightly regression tests**: Builds run daily at 2 AM
3. **Use Pipeline for complex workflows**: Better control and visibility
4. **Archive screenshots**: Helpful for debugging failures
5. **Set up email alerts**: Get notified of build failures

---

## 🆘 Need Help?

- GitHub Docs: https://docs.github.com
- Jenkins Docs: https://www.jenkins.io/doc/
- TestNG: https://testng.org/doc/

---

**Your Framework is Ready for CI/CD! 🚀**

Repository: https://github.com/boyallaradhika/orange_HRM_framework

