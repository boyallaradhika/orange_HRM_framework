#!/bin/bash

# GitHub Push Script for OrangeHRM Automation Framework
# This script helps you push your code to GitHub

echo "=========================================="
echo "GitHub Push Helper Script"
echo "=========================================="
echo ""

# Check if git is initialized
if [ ! -d .git ]; then
    echo "❌ Error: Not a git repository"
    exit 1
fi

# Check current remote
echo "📡 Checking current remote configuration..."
git remote -v
echo ""

# Check if there are any uncommitted changes
if ! git diff-index --quiet HEAD --; then
    echo "⚠️  You have uncommitted changes!"
    echo "📝 Staging all changes..."
    git add .

    echo "💬 Enter commit message (or press Enter for default):"
    read commit_message

    if [ -z "$commit_message" ]; then
        commit_message="Update automation framework"
    fi

    echo "📦 Committing changes..."
    git commit -m "$commit_message"
else
    echo "✅ No uncommitted changes found"
fi

echo ""
echo "🚀 Ready to push to GitHub!"
echo "📌 Repository: https://github.com/boyallaradhika/orange_HRM_framework.git"
echo ""
echo "⚠️  IMPORTANT: When prompted for password, use your Personal Access Token, NOT your GitHub password!"
echo ""
echo "Don't have a token? Follow these steps:"
echo "1. Go to GitHub.com → Settings → Developer settings"
echo "2. Personal access tokens → Tokens (classic)"
echo "3. Generate new token with 'repo' scope"
echo "4. Copy the token and use it as password"
echo ""
read -p "Press Enter to continue with push..."

# Attempt to push
echo ""
echo "📤 Pushing to GitHub..."
if git push -u origin main; then
    echo ""
    echo "✅ SUCCESS! Code pushed to GitHub!"
    echo "🌐 View your repository: https://github.com/boyallaradhika/orange_HRM_framework"
    echo ""
    echo "📋 Next steps:"
    echo "   1. Verify files on GitHub"
    echo "   2. Set up Jenkins (see JENKINS_SETUP.md)"
    echo "   3. Configure webhooks for auto-builds"
else
    echo ""
    echo "❌ Push failed!"
    echo ""
    echo "Common solutions:"
    echo "1. Make sure you're using Personal Access Token as password"
    echo "2. Check your internet connection"
    echo "3. Verify repository URL: git remote -v"
    echo ""
    echo "For SSH setup, see: GITHUB_PUSH_GUIDE.md"
fi

echo ""
echo "=========================================="

