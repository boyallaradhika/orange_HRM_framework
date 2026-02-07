# How to Get Personal Access Token from GitHub - Visual Guide

## 🔑 Step-by-Step Instructions (With Screenshots Descriptions)

### Step 1: Go to GitHub Settings

1. **Click your profile picture** (top-right corner of GitHub)
2. Click **"Settings"** from the dropdown menu

   OR directly visit: https://github.com/settings/tokens

---

### Step 2: Navigate to Developer Settings

1. Scroll down the left sidebar
2. Click **"Developer settings"** (at the very bottom)

---

### Step 3: Access Personal Access Tokens

1. In the left sidebar, click **"Personal access tokens"**
2. Click **"Tokens (classic)"**

---

### Step 4: Generate New Token

1. Click the **"Generate new token"** button (top-right)
2. Select **"Generate new token (classic)"**

---

### Step 5: Configure Your Token

**Fill in the form:**

#### Note (Required)
- Enter a descriptive name: `OrangeHRM Automation Framework`
- This helps you remember what this token is for

#### Expiration (Required)
- Choose expiration period:
  - **7 days** (most secure)
  - **30 days**
  - **60 days**
  - **90 days**
  - **Custom** (set your own date)
  - **No expiration** (⚠️ less secure but convenient)

For this project, select: **No expiration** or **90 days**

#### Select Scopes (IMPORTANT!)

**For pushing code to GitHub, you MUST check:**

✅ **repo** (Full control of private repositories)
   - This automatically checks all sub-items:
     - repo:status
     - repo_deployment
     - public_repo
     - repo:invite
     - security_events

**Optional scopes** (not needed for basic push):
- ☐ workflow (if using GitHub Actions)
- ☐ write:packages (if publishing packages)
- ☐ delete:packages (if deleting packages)
- ☐ admin:org (if managing organizations)
- ☐ admin:public_key
- ☐ admin:repo_hook
- ☐ admin:org_hook
- ☐ gist
- ☐ notifications
- ☐ user
- ☐ delete_repo
- ☐ write:discussion
- ☐ admin:enterprise

---

### Step 6: Generate Token

1. Scroll to the bottom
2. Click the green **"Generate token"** button

---

### Step 7: Copy Your Token

**⚠️ CRITICAL - READ THIS!**

After clicking generate, you'll see your new token:

```
ghp_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
```

**COPY IT IMMEDIATELY!**

- Click the **copy icon** (📋) next to the token
- OR manually select and copy the entire token

**⚠️ WARNING**: You will NEVER see this token again! If you lose it, you'll have to generate a new one.

---

### Step 8: Save Your Token Securely

**Store it in one of these places:**

1. **Password Manager** (Recommended)
   - 1Password
   - LastPass
   - Bitwarden
   - etc.

2. **Secure Note** (Temporary)
   - Apple Notes (locked)
   - Secure text file

3. **Environment Variable** (For scripts)
   ```bash
   # Add to ~/.zshrc
   export GITHUB_TOKEN="ghp_your_token_here"
   ```

**DO NOT:**
- ❌ Share it with anyone
- ❌ Commit it to Git
- ❌ Post it publicly
- ❌ Store in plain text files in your project

---

## 🚀 Using Your Token to Push to GitHub

### When you run:
```bash
git push -u origin main
```

### You'll be prompted:
```
Username for 'https://github.com': boyallaradhika
Password for 'https://boyallaradhika@github.com': [PASTE YOUR TOKEN HERE]
```

**Enter:**
- **Username**: `boyallaradhika`
- **Password**: Paste your Personal Access Token (NOT your GitHub password!)

---

## 💡 Quick Visual Summary

```
GitHub Profile → Settings
    ↓
Developer settings (bottom of sidebar)
    ↓
Personal access tokens → Tokens (classic)
    ↓
Generate new token (classic)
    ↓
Fill form:
  - Note: "OrangeHRM Framework"
  - Expiration: No expiration (or 90 days)
  - Scopes: ✅ repo
    ↓
Generate token
    ↓
COPY TOKEN IMMEDIATELY!
    ↓
Save in password manager
    ↓
Use as password when pushing to GitHub
```

---

## 🔗 Direct Links

- **Personal Access Tokens**: https://github.com/settings/tokens
- **Generate New Token**: https://github.com/settings/tokens/new

---

## 📝 Token Format

Your token will look like this:
```
ghp_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx
```

- Always starts with `ghp_`
- 40 characters long
- Mix of letters and numbers

---

## ⏰ Token Expiration

If your token expires:
1. Go back to https://github.com/settings/tokens
2. Click "Generate new token"
3. Follow the same steps
4. Replace old token with new token

---

## 🔄 Alternative: Use SSH Keys (No Token Needed)

If you don't want to use tokens, you can use SSH keys instead:

See: `GITHUB_PUSH_GUIDE.md` - Section on SSH setup

---

## ✅ Verification

After creating token, test it:

```bash
cd /Users/Radha/IdeaProjects/Radhika
git push -u origin main
```

If successful, you'll see:
```
Writing objects: 100% ...
To https://github.com/boyallaradhika/orange_HRM_framework.git
 * [new branch]      main -> main
```

---

## 🆘 Troubleshooting

### Token doesn't work?

**Check:**
1. Did you select the `repo` scope?
2. Did you copy the entire token?
3. Is the token expired?
4. Are you using the token as password (not your GitHub password)?

### Lost your token?

**Solution:**
1. Go to https://github.com/settings/tokens
2. Delete the old token
3. Generate a new one
4. Copy and save it

---

## 🔒 Security Best Practices

1. ✅ Use password manager
2. ✅ Set expiration dates
3. ✅ Only grant necessary scopes
4. ✅ Regenerate periodically
5. ✅ Delete unused tokens
6. ❌ Never commit tokens to Git
7. ❌ Never share tokens

---

## 📱 Managing Your Tokens

View all your tokens:
- Go to: https://github.com/settings/tokens
- See list of all tokens
- Delete unused ones
- Check when they were last used

---

**Now go create your token and push to GitHub! 🚀**

Direct link: https://github.com/settings/tokens/new

