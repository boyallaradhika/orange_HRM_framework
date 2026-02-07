# Command Reference Sheet - OrangeHRM Framework

## 🚀 GITHUB COMMANDS

### Push to GitHub (First Time)
```bash
cd /Users/Radha/IdeaProjects/Radhika
git push -u origin main
```

### Using Helper Script
```bash
cd /Users/Radha/IdeaProjects/Radhika
./push-to-github.sh
```

### Check Status
```bash
git status
```

### View Commits
```bash
git log --oneline
```

### Future Pushes (After Initial Push)
```bash
git add .
git commit -m "Your message"
git push
```

### Pull Latest Changes
```bash
git pull origin main
```

### View Remote
```bash
git remote -v
```

### Reset Remote (If Needed)
```bash
git remote remove origin
git remote add origin https://github.com/boyallaradhika/orange_HRM_framework.git
```

---

## 🧪 MAVEN TEST COMMANDS

### Run All Tests
```bash
mvn clean test
```

### Run Smoke Tests
```bash
mvn clean test -DsuiteXmlFile=testng-smoke.xml
```

### Run Regression Tests
```bash
mvn clean test -DsuiteXmlFile=testng-regression.xml
```

### Run Specific Test Class
```bash
mvn test -Dtest=LoginTest
mvn test -Dtest=AdminTest
mvn test -Dtest=PIMTest
```

### Run Specific Test Method
```bash
mvn test -Dtest=LoginTest#testLoginWithValidCredentials
```

### Compile Only (No Tests)
```bash
mvn clean compile
```

### Install Dependencies
```bash
mvn clean install -DskipTests
```

### Update Dependencies
```bash
mvn clean install -U
```

### Clean Build
```bash
mvn clean
```

---

## 🔧 JENKINS COMMANDS

### Install Jenkins
```bash
brew install jenkins-lts
```

### Start Jenkins
```bash
brew services start jenkins-lts
```

### Stop Jenkins
```bash
brew services stop jenkins-lts
```

### Restart Jenkins
```bash
brew services restart jenkins-lts
```

### Get Initial Password
```bash
cat ~/.jenkins/secrets/initialAdminPassword
```

### Check Jenkins Status
```bash
brew services list | grep jenkins
```

### Access Jenkins
```
http://localhost:8080
```

### Jenkins Home Directory
```bash
cd ~/.jenkins
```

### View Jenkins Logs
```bash
tail -f ~/.jenkins/logs/jenkins.log
```

---

## 📁 PROJECT NAVIGATION

### Go to Project
```bash
cd /Users/Radha/IdeaProjects/Radhika
```

### List Files
```bash
ls -la
```

### View Structure
```bash
tree -L 3
```

### View README
```bash
cat README.md
```

### Open in Finder
```bash
open .
```

### Open in IntelliJ
```bash
open Radhika.iml
```

---

## 📊 VIEW REPORTS

### Open Extent Report (after test run)
```bash
open test-output/extent-reports/OrangeHRM-Test-Report.html
```

### Open TestNG Report
```bash
open test-output/index.html
```

### View Screenshots
```bash
ls -l screenshots/
```

### View Logs
```bash
tail -f logs/application.log
```

### View Latest Log
```bash
cat logs/application.log
```

---

## 🔍 USEFUL CHECKS

### Check Java Version
```bash
java -version
```

### Check Maven Version
```bash
mvn -version
```

### Check Git Version
```bash
git --version
```

### Check if Chrome is Installed
```bash
/Applications/Google\ Chrome.app/Contents/MacOS/Google\ Chrome --version
```

### Find Java Home
```bash
/usr/libexec/java_home
```

### Find Maven Path
```bash
which mvn
```

---

## 🛠️ CONFIGURATION EDITS

### Edit Config Properties
```bash
nano src/test/resources/config/config.properties
```

### Change Browser to Firefox
```bash
sed -i '' 's/browser=.*/browser=firefox/' src/test/resources/config/config.properties
```

### Enable Headless Mode
```bash
sed -i '' 's/headless=.*/headless=true/' src/test/resources/config/config.properties
```

### Disable Headless Mode
```bash
sed -i '' 's/headless=.*/headless=false/' src/test/resources/config/config.properties
```

---

## 🔐 SSH KEY SETUP (Optional)

### Generate SSH Key
```bash
ssh-keygen -t ed25519 -C "your_email@example.com"
```

### Start SSH Agent
```bash
eval "$(ssh-agent -s)"
```

### Add SSH Key
```bash
ssh-add ~/.ssh/id_ed25519
```

### Copy SSH Public Key
```bash
cat ~/.ssh/id_ed25519.pub | pbcopy
```

### Test SSH Connection
```bash
ssh -T git@github.com
```

### Change to SSH Remote
```bash
git remote set-url origin git@github.com:boyallaradhika/orange_HRM_framework.git
```

---

## 🧹 CLEANUP COMMANDS

### Clean Maven Build
```bash
mvn clean
```

### Remove Test Output
```bash
rm -rf test-output/
```

### Clear Screenshots
```bash
rm -rf screenshots/*.png
```

### Clear Logs
```bash
rm -rf logs/*.log
```

### Full Cleanup
```bash
mvn clean && rm -rf test-output/ screenshots/*.png logs/*.log
```

---

## 📦 DEPENDENCY MANAGEMENT

### Download Dependencies
```bash
mvn dependency:resolve
```

### Update Dependencies
```bash
mvn versions:display-dependency-updates
```

### Dependency Tree
```bash
mvn dependency:tree
```

---

## 🐛 TROUBLESHOOTING COMMANDS

### Force Maven Update
```bash
mvn clean install -U -DskipTests
```

### Skip Tests
```bash
mvn clean install -DskipTests
```

### Debug Mode
```bash
mvn test -X
```

### Test Specific Browser
```bash
mvn test -Dbrowser=firefox
```

### Test in Headless
```bash
mvn test -Dheadless=true
```

---

## 📝 QUICK REFERENCE

### Most Common Commands

```bash
# Navigate to project
cd /Users/Radha/IdeaProjects/Radhika

# Run tests
mvn clean test

# Push to GitHub
git add .
git commit -m "Update"
git push

# View report
open test-output/extent-reports/OrangeHRM-Test-Report.html

# Start Jenkins
brew services start jenkins-lts
```

---

## 🌐 IMPORTANT URLS

### Your Repository
```
https://github.com/boyallaradhika/orange_HRM_framework
```

### Application Under Test
```
https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
```

### Jenkins (Local)
```
http://localhost:8080
```

### GitHub Settings
```
https://github.com/settings/tokens
```

---

## 💡 PRO TIPS

### Create Alias for Quick Access
Add to ~/.zshrc:
```bash
alias orange="cd /Users/Radha/IdeaProjects/Radhika"
alias orangetest="cd /Users/Radha/IdeaProjects/Radhika && mvn clean test"
alias orangesmoke="cd /Users/Radha/IdeaProjects/Radhika && mvn test -DsuiteXmlFile=testng-smoke.xml"
```

Then reload:
```bash
source ~/.zshrc
```

Usage:
```bash
orange          # Go to project
orangetest      # Run all tests
orangesmoke     # Run smoke tests
```

---

## 📞 HELP COMMANDS

### View Guide
```bash
cat QUICK_START_GUIDE.md
cat GITHUB_PUSH_GUIDE.md
cat JENKINS_SETUP.md
```

### Open Guide in Browser (if Markdown viewer installed)
```bash
open README.md
```

---

**Save this file for quick reference!**

All commands tested on macOS with zsh shell.

