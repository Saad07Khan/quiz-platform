# Troubleshooting Guide

Common issues and their solutions when running the MINE Quiz Platform.

## Backend Issues

### 1. Backend Won't Start

**Symptom:** Error when running `mvn spring-boot:run`

**Possible Causes & Solutions:**

#### Java Version Issue
```
Error: Java version not supported
```
**Solution:**
```bash
# Check Java version (need 17+)
java -version

# Install Java 17 if needed (Ubuntu)
sudo apt install openjdk-17-jdk

# Set JAVA_HOME
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64
```

#### Port Already in Use
```
Error: Port 8080 already in use
```
**Solution:**
```bash
# Find process using port 8080
lsof -i :8080  # Mac/Linux
netstat -ano | findstr :8080  # Windows

# Kill the process
kill -9 <PID>  # Mac/Linux
taskkill /PID <PID> /F  # Windows

# Or change port in application.properties
server.port=8081
```

#### Maven Dependencies Not Downloaded
```
Error: Cannot resolve dependencies
```
**Solution:**
```bash
# Force update
mvn clean install -U

# Clear local repository
rm -rf ~/.m2/repository
mvn clean install
```

### 2. Gemini API Issues

**Symptom:** Quiz generation fails

#### API Key Not Set
```
Error: API key is null or empty
```
**Solution:**
```bash
# Set environment variable
export GEMINI_API_KEY=your-key-here

# Or add to application.properties
gemini.api.key=your-key-here

# Verify it's set
echo $GEMINI_API_KEY
```

#### Invalid API Key
```
Error: 401 Unauthorized
```
**Solution:**
1. Get new API key from [Google AI Studio](https://makersuite.google.com/app/apikey)
2. Make sure no extra spaces
3. Check key hasn't expired

#### Rate Limit Exceeded
```
Error: 429 Too Many Requests
```
**Solution:**
- Free tier: 60 requests/minute
- Wait 1 minute
- Implement caching to reduce requests

#### API Response Parsing Error
```
Error: Failed to parse quiz response
```
**Solution:**
- Check logs for actual response
- Gemini might have returned markdown instead of JSON
- Retry quiz generation
- Check article content isn't too long

### 3. Database Issues

#### H2 Console Won't Open
```
Cannot access http://localhost:8080/h2-console
```
**Solution:**
Check `application.properties`:
```properties
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

#### Data Not Persisting
**Cause:** H2 is in-memory

**Solution:**
For persistence, change to file-based:
```properties
spring.datasource.url=jdbc:h2:file:./data/quizdb
```

#### Schema Creation Failed
```
Error: Table already exists
```
**Solution:**
```properties
# Change DDL mode
spring.jpa.hibernate.ddl-auto=create-drop  # Recreate each time
# or
spring.jpa.hibernate.ddl-auto=update  # Update schema only
```

## Frontend Issues

### 1. Frontend Won't Start

#### Node Modules Not Installed
```
Error: Cannot find module 'react'
```
**Solution:**
```bash
cd frontend
rm -rf node_modules package-lock.json
npm install
```

#### Port 3000 Already in Use
```
Error: Port 3000 is already in use
```
**Solution:**
```bash
# Change port in vite.config.js
server: {
  port: 3001
}

# Or kill process
lsof -i :3000
kill -9 <PID>
```

#### Vite Build Errors
```
Error: Failed to resolve import
```
**Solution:**
```bash
# Clear cache
rm -rf node_modules/.vite
npm run dev
```

### 2. API Connection Issues

#### CORS Errors
```
Access to fetch blocked by CORS policy
```
**Solution:**
1. Check backend is running on port 8080
2. Verify CORS configuration in `WebConfig.java`
3. Add your frontend URL to allowed origins:
```java
@Value("${cors.allowed.origins}")
private String allowedOrigins; // Should include localhost:3000
```

#### Cannot Connect to Backend
```
Error: Network Error
```
**Solution:**
```bash
# Check backend is running
curl http://localhost:8080/api/articles

# Check API URL in .env
VITE_API_URL=http://localhost:8080/api  # Must match backend

# Restart frontend
npm run dev
```

#### 404 Not Found
```
GET http://localhost:8080/api/articles 404
```
**Solution:**
- Backend not started
- Wrong API endpoint
- Check browser console for actual URL

### 3. UI Issues

#### Styles Not Loading
```
Tailwind classes not working
```
**Solution:**
```bash
# Rebuild CSS
npm run dev

# Check tailwind.config.js content paths
content: ["./index.html", "./src/**/*.{js,jsx}"]

# Verify index.css has Tailwind directives
@tailwind base;
@tailwind components;
@tailwind utilities;
```

#### Images Not Loading
```
404 on image paths
```
**Solution:**
- Place images in `public/` folder
- Reference as `/image.png` not `./image.png`

#### React Router 404
```
Cannot GET /article/1
```
**Solution:**
- Only happens in production
- Configure server for SPA:
```nginx
# nginx
try_files $uri /index.html;
```

## Runtime Issues

### 1. Quiz Generation Issues

#### Quiz Stuck in GENERATING
**Symptom:** Status never changes from GENERATING

**Solution:**
1. Check backend logs
2. Verify Gemini API key
3. Check network connectivity
4. Manually set status to FAILED in DB:
```sql
UPDATE quizzes SET status = 'FAILED' WHERE id = 1;
```

#### Quiz Questions Are Poor Quality
**Symptom:** Questions don't make sense

**Solution:**
- Article content might be too short
- Adjust prompt in `QuizGenerationService.java`
- Increase temperature for variety
- Add more context to prompt

#### Duplicate Quizzes Generated
**Symptom:** Multiple quizzes for same article

**Solution:**
- Backend checks for existing quiz
- Check `QuizService.generateQuizSync()` logic
- Verify database constraints

### 2. Quiz Taking Issues

#### Answers Not Saving
**Symptom:** Answers disappear on navigation

**Solution:**
- State managed in React component
- Don't refresh page during quiz
- Answers stored in memory until submission

#### Submit Button Disabled
**Symptom:** Can't submit quiz

**Solution:**
- Wait for `submitting` state to complete
- Check browser console for errors
- Verify all questions have IDs

#### Results Not Showing
**Symptom:** Blank results page

**Solution:**
```javascript
// Check results object in browser console
console.log(results);

// Verify API response format matches QuizResultDTO
```

## Performance Issues

### 1. Slow Quiz Generation

**Symptom:** Takes >2 minutes

**Possible Causes:**
- Gemini API latency
- Article too long (>8000 chars)
- Network issues

**Solutions:**
- Truncate long articles
- Implement caching
- Use async generation
- Add timeout handling

### 2. Slow Page Load

**Symptom:** Frontend takes long to load

**Solutions:**
```bash
# Production build
npm run build

# Analyze bundle
npm run build -- --analyze

# Code splitting
# Lazy load routes in App.jsx
const QuizPage = lazy(() => import('./pages/QuizPage'));
```

### 3. High Memory Usage

**Symptom:** Backend uses too much RAM

**Solutions:**
```properties
# Adjust JVM settings
JAVA_OPTS="-Xmx512m -Xms256m"

# In application.properties
spring.jpa.properties.hibernate.jdbc.batch_size=20
spring.jpa.properties.hibernate.order_inserts=true
```

## Deployment Issues

### 1. Railway Deployment

#### Build Fails
```
Error: Build failed
```
**Solution:**
- Check Java version in deployment
- Verify pom.xml is correct
- Check build logs
- Set `GEMINI_API_KEY` environment variable

#### App Crashes on Start
```
Application failed to start
```
**Solution:**
```bash
# Check Railway logs
railway logs

# Common fixes:
# 1. Set port from environment
server.port=${PORT:8080}

# 2. Set database URL
spring.datasource.url=${DATABASE_URL}
```

### 2. Vercel Deployment

#### API Calls Failing
```
TypeError: Failed to fetch
```
**Solution:**
1. Set `VITE_API_URL` to production backend URL
2. Update CORS in backend to allow Vercel domain
3. Use HTTPS URLs

#### Build Fails
```
Error: Command failed
```
**Solution:**
```bash
# Check build command
npm run build

# Verify all dependencies in package.json
# Check Node version
```

## Browser-Specific Issues

### 1. Safari Issues

#### LocalStorage Not Working
**Solution:**
- Check Privacy settings
- Disable "Prevent Cross-Site Tracking"

### 2. Chrome Issues

#### CORS Errors in Development
**Solution:**
```bash
# Start Chrome with disabled security (dev only!)
# Mac
open -na "Google Chrome" --args --disable-web-security --user-data-dir=/tmp/chrome

# Windows
chrome.exe --disable-web-security --user-data-dir=c:/temp/chrome
```

### 3. Firefox Issues

#### Fetch Errors
**Solution:**
- Clear cache
- Disable tracking protection for localhost

## Data Issues

### 1. Articles Not Showing

**Symptom:** Empty article list

**Solution:**
```bash
# Check if DataInitializer ran
# Connect to H2 console
# Run: SELECT * FROM articles;

# If empty, restart backend
mvn spring-boot:run
```

### 2. Quiz Questions Missing

**Symptom:** Quiz shows but no questions

**Solution:**
```sql
# Check database
SELECT * FROM questions WHERE quiz_id = 1;

# If empty, quiz generation failed
# Check status
SELECT status, error_message FROM quizzes WHERE id = 1;
```

## Logging and Debugging

### Enable Debug Logging

```properties
# application.properties
logging.level.com.mine=DEBUG
logging.level.org.springframework.web=DEBUG

# For SQL queries
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

### Frontend Debugging

```javascript
// Add to components
console.log('State:', state);
console.log('Props:', props);

// React DevTools
// Install browser extension

// Network tab
// Check API calls
// Verify request/response
```

### Backend Debugging

```java
// Add to services
log.debug("Quiz generation started for article: {}", articleId);
log.error("Error generating quiz", exception);

// Or use IDE debugger
// IntelliJ: Set breakpoints, Run in Debug mode
```

## Getting Help

### Before Asking for Help

1. Check all logs (backend and frontend)
2. Verify environment variables are set
3. Try in incognito mode
4. Clear cache and restart
5. Check this troubleshooting guide

### Where to Get Help

1. **GitHub Issues**: Report bugs
2. **Email**: admin@mineglobal.org
3. **Logs**: Always include error logs
4. **Screenshots**: Visual issues

### Creating a Good Bug Report

Include:
1. **Environment**: OS, Java version, Node version
2. **Steps to Reproduce**: What did you do?
3. **Expected Behavior**: What should happen?
4. **Actual Behavior**: What actually happened?
5. **Logs**: Error messages
6. **Screenshots**: If applicable

Example:
```
**Environment:**
- OS: macOS 13.0
- Java: OpenJDK 17
- Node: v18.17.0

**Steps to Reproduce:**
1. Start backend
2. Navigate to article 1
3. Click "Generate Quiz"
4. Wait 60 seconds

**Expected:** Quiz generated successfully

**Actual:** Error 500, see logs below

**Logs:**
[paste error logs here]
```

---

**Still stuck? Email us at admin@mineglobal.org with your bug report!**
