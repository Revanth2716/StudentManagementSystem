# 🚀 HOW TO PUSH THIS PROJECT TO GITHUB
# Follow these steps exactly — takes only 5 minutes!

# ─────────────────────────────────────────
# STEP 1: Install Git (if not installed)
# ─────────────────────────────────────────
# Windows: Download from https://git-scm.com/download/win
# Mac:     brew install git
# Linux:   sudo apt install git

# ─────────────────────────────────────────
# STEP 2: Configure Git (first time only)
# ─────────────────────────────────────────
git config --global user.name "Your Name"
git config --global user.email "your@email.com"

# ─────────────────────────────────────────
# STEP 3: Create a GitHub Repository
# ─────────────────────────────────────────
# 1. Go to https://github.com
# 2. Click "+" → "New repository"
# 3. Name it: StudentManagementSystem
# 4. Set to Public
# 5. Do NOT check "Initialize with README" (we already have one)
# 6. Click "Create repository"

# ─────────────────────────────────────────
# STEP 4: Open Terminal / Command Prompt
#         and navigate to project folder
# ─────────────────────────────────────────
cd path/to/StudentManagementSystem

# ─────────────────────────────────────────
# STEP 5: Initialize Git & Push
# ─────────────────────────────────────────
git init
git add .
git commit -m "🎓 Initial commit: Student Management System (Java + SQLite)"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/StudentManagementSystem.git
git push -u origin main

# ─────────────────────────────────────────
# STEP 6: Done! 🎉
# ─────────────────────────────────────────
# Visit: https://github.com/YOUR_USERNAME/StudentManagementSystem
# Your project is now LIVE on GitHub!

# ─────────────────────────────────────────
# FUTURE UPDATES (whenever you make changes)
# ─────────────────────────────────────────
git add .
git commit -m "your message here"
git push
