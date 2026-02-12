# GitHub Repository Setup Guide

## Step 1: Create a New GitHub Repository

1. **Go to GitHub**: Open your browser and navigate to https://github.com/new
   
2. **Fill in Repository Details**:
   - **Repository name**: `task-management-api` (or your preferred name)
   - **Description**: `RESTful Task Management API built with Spring Boot - Assignment Project`
   - **Visibility**: Choose **Public** (recommended for portfolio) or **Private**
   - **DO NOT** initialize with README, .gitignore, or license (we already have these)

3. **Click**: "Create repository"

## Step 2: Push Your Code to GitHub

After creating the repository, GitHub will show you commands. Use these commands in PowerShell:

### Option A: If this is your first time using Git with GitHub

```powershell
# Navigate to your project directory
cd "c:\Users\abhis\Downloads\bookMyShowJuly2022-master\task-management-api"

# Configure Git (if not already done)
git config --global user.name "Your Name"
git config --global user.email "your.email@example.com"

# Add the remote repository (replace YOUR_USERNAME with your GitHub username)
git remote add origin https://github.com/YOUR_USERNAME/task-management-api.git

# Rename branch to main (GitHub's default)
git branch -M main

# Push your code
git push -u origin main
```

### Option B: If you've used Git before

```powershell
# Navigate to your project directory
cd "c:\Users\abhis\Downloads\bookMyShowJuly2022-master\task-management-api"

# Add the remote repository (replace YOUR_USERNAME with your GitHub username)
git remote add origin https://github.com/YOUR_USERNAME/task-management-api.git

# Rename branch to main
git branch -M main

# Push your code
git push -u origin main
```

## Step 3: Verify Upload

1. Go to your repository on GitHub: `https://github.com/YOUR_USERNAME/task-management-api`
2. You should see all your files including:
   - ✅ README.md
   - ✅ pom.xml
   - ✅ src/ directory
   - ✅ All documentation files
   - ✅ .gitignore

## Step 4: Add Repository Description and Topics (Optional but Recommended)

1. On your repository page, click the ⚙️ (settings gear) next to "About"
2. Add description: `RESTful Task Management API built with Spring Boot demonstrating CRUD operations, JPA, validation, error handling, and comprehensive testing`
3. Add topics (tags): 
   - `spring-boot`
   - `rest-api`
   - `java`
   - `jpa`
   - `maven`
   - `task-management`
   - `crud-api`
   - `spring-data-jpa`
4. Click "Save changes"

## Troubleshooting

### Issue: "remote origin already exists"
```powershell
git remote remove origin
git remote add origin https://github.com/YOUR_USERNAME/task-management-api.git
```

### Issue: Authentication Required
If GitHub asks for authentication:
1. **Use Personal Access Token** (recommended):
   - Go to GitHub Settings → Developer settings → Personal access tokens → Tokens (classic)
   - Generate new token with `repo` scope
   - Use the token as your password when pushing

2. **Or use GitHub CLI**:
   ```powershell
   # Install GitHub CLI from: https://cli.github.com/
   gh auth login
   ```

### Issue: Permission Denied
Make sure you're using the correct GitHub username in the remote URL.

## Quick Copy-Paste Commands

**Replace `YOUR_USERNAME` with your actual GitHub username before running!**

```powershell
cd "c:\Users\abhis\Downloads\bookMyShowJuly2022-master\task-management-api"
git remote add origin https://github.com/YOUR_USERNAME/task-management-api.git
git branch -M main
git push -u origin main
```

## After Successful Push

Your repository will be live at:
```
https://github.com/YOUR_USERNAME/task-management-api
```

You can now:
- ✅ Share the repository link for your assignment submission
- ✅ Clone it on other machines
- ✅ Collaborate with others
- ✅ Add it to your portfolio

## What's Already Committed

Your repository includes:
- ✅ Complete Spring Boot application
- ✅ All source code (controllers, services, repositories, models)
- ✅ Comprehensive test suite (unit + integration tests)
- ✅ Full documentation (README, setup guide, API examples, project summary)
- ✅ Maven configuration (pom.xml)
- ✅ Application configuration
- ✅ .gitignore file

## Repository Stats

Once pushed, your repository will show:
- **Language**: Java
- **Files**: 20+ files
- **Lines of Code**: ~2300 lines
- **Commits**: 2 commits
- **Branches**: 1 (main)

---

**Need Help?** If you encounter any issues, let me know!
