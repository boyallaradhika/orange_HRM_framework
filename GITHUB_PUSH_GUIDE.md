# GitHub Push Guide

## Step 1: Create Personal Access Token (Required for HTTPS)

### Creating a Personal Access Token:

1. **Go to GitHub Settings**
   - Click your profile picture (top right) → Settings
   - Scroll down to "Developer settings" (bottom left)
   - Click "Personal access tokens" → "Tokens (classic)"

2. **Generate New Token**
   - Click "Generate new token (classic)"
   - Note: Give it a descriptive name like "OrangeHRM Automation Framework"
   - Expiration: Choose "No expiration" or your preferred duration
   - **Select scopes**: 
     - ✅ `repo` (Full control of private repositories) - Check this!
   - Click "Generate token" at the bottom

3. **Copy the Token**
   - ⚠️ **IMPORTANT**: Copy the token immediately! You won't see it again
   - Store it safely (use a password manager)

---

## Step 2: Push to GitHub (Using HTTPS)

### Option A: Using Terminal

```bash
# Navigate to your project
cd /Users/Radha/IdeaProjects/Radhika

# Verify remote is set
git remote -v

# Push to GitHub
git push -u origin main
```

When prompted:
- **Username**: `boyallaradhika`
- **Password**: Paste your Personal Access Token (not your GitHub password!)

---

## Step 3: Alternative - Use SSH (Recommended for Long-term)

### Setting up SSH:

1. **Generate SSH Key** (if you don't have one):
```bash
# Generate new SSH key
ssh-keygen -t ed25519 -C "your_email@example.com"

# Press Enter to accept default location
# Press Enter twice for no passphrase (or create one for security)

# Start SSH agent
eval "$(ssh-agent -s)"

# Add SSH key to agent
ssh-add ~/.ssh/id_ed25519

# Copy SSH key to clipboard
cat ~/.ssh/id_ed25519.pub | pbcopy
```

2. **Add SSH Key to GitHub**:
   - Go to GitHub → Settings → SSH and GPG keys
   - Click "New SSH key"
   - Title: "MacBook Pro" (or your computer name)
   - Paste the key from clipboard
   - Click "Add SSH key"

3. **Change Remote to SSH**:
```bash
cd /Users/Radha/IdeaProjects/Radhika
git remote set-url origin git@github.com:boyallaradhika/orange_HRM_framework.git
git push -u origin main
```

---

## Step 4: Verify Push Was Successful

1. Go to: https://github.com/boyallaradhika/orange_HRM_framework
2. You should see all your files and the README

---

## Future Commits (After Initial Push)

```bash
# After making changes
git add .
git commit -m "Your commit message"
git push
```

---

## Troubleshooting

### Issue: Authentication Failed
**Solution**: Make sure you're using the Personal Access Token as password, not your GitHub password

### Issue: Permission Denied (SSH)
**Solution**: 
```bash
# Test SSH connection
ssh -T git@github.com
# Should say: "Hi boyallaradhika! You've successfully authenticated..."
```

### Issue: Remote Already Exists
**Solution**:
```bash
# Remove old remote
git remote remove origin

# Add new remote
git remote add origin https://github.com/boyallaradhika/orange_HRM_framework.git

# Push
git push -u origin main
```

---

## Quick Reference Commands

```bash
# Check current remote
git remote -v

# Check status
git status

# See commit history
git log --oneline

# Pull latest changes
git pull origin main

# Push changes
git push origin main
```

---

## Next Step: Jenkins Integration
See `JENKINS_SETUP.md` for complete Jenkins integration guide.

