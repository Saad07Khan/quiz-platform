# Quick Start Guide - 5 Minutes to Running App

Get the MINE Quiz Platform running in 5 minutes!

## ⚡ Prerequisites Check

```bash
# Check Java (need 17+)
java -version

# Check Node (need 18+)
node -version

# Check Maven
mvn -version
```

Don't have them? Install:
- **Java**: https://adoptium.net/
- **Node**: https://nodejs.org/
- **Maven**: https://maven.apache.org/install.html

## 🔑 Step 1: Get Free Gemini API Key (2 minutes)

1. Visit: https://makersuite.google.com/app/apikey
2. Click "Create API Key"
3. Copy the key (looks like: `AIzaSyD...`)

## 🚀 Step 2: Run the App (3 minutes)

### Option A: Use Start Script (Easiest)

**Mac/Linux:**
```bash
# Navigate to project
cd substack-quiz-mvp

# Set API key
export GEMINI_API_KEY=your-api-key-here

# Run
./start.sh
```

**Windows:**
```cmd
cd substack-quiz-mvp
set GEMINI_API_KEY=your-api-key-here
start.bat
```

### Option B: Manual Start

**Terminal 1 - Backend:**
```bash
cd backend
export GEMINI_API_KEY=your-api-key-here
mvn spring-boot:run
```

**Terminal 2 - Frontend:**
```bash
cd frontend
npm install
npm run dev
```

## ✅ Step 3: Open App

Visit: **http://localhost:3000**

You should see the MINE articles!

## 🎯 Test the Quiz Feature

1. Click any article
2. Click "Generate Quiz" button
3. Wait 30-60 seconds ⏳
4. Take the quiz!
5. See your results 🎉

## 🐛 Something Wrong?

### Backend won't start?
```bash
# Check if port 8080 is free
lsof -i :8080  # Mac/Linux
netstat -ano | findstr :8080  # Windows

# Kill process if needed
kill -9 <PID>
```

### Frontend won't start?
```bash
cd frontend
rm -rf node_modules
npm install
npm run dev
```

### Quiz generation fails?
```bash
# Verify API key is set
echo $GEMINI_API_KEY

# Check backend logs
# Should see: "Successfully generated quiz with 15 questions"
```

### Still stuck?
See full [Troubleshooting Guide](TROUBLESHOOTING.md)

## 📖 What's Next?

- Read [README.md](README.md) for full features
- See [API_TESTING.md](API_TESTING.md) for testing
- Check [PROJECT_SUMMARY.md](PROJECT_SUMMARY.md) for details

## 🎓 First Time Using?

### Create Your First Quiz

1. **Open app**: http://localhost:3000
2. **Pick article**: Click "The Resource Curse"
3. **Generate**: Click "Generate Quiz" button
4. **Wait**: AI is creating questions (30-60 sec)
5. **Start**: Click "Take Quiz"
6. **Answer**: Pick answers, navigate with buttons
7. **Submit**: Click "Submit Quiz"
8. **Results**: See your score and explanations!

### Pro Tips

- 💡 Quiz is cached - won't regenerate unless you clear DB
- 📊 Check H2 console: http://localhost:8080/h2-console
- 🔄 Retake quiz anytime from results page
- 📱 Works on mobile too!

## 🎯 Common First-Time Issues

### "Quiz generation failed"
- **Cause**: API key not set or invalid
- **Fix**: Double-check your GEMINI_API_KEY

### "Cannot connect to backend"
- **Cause**: Backend not running
- **Fix**: Make sure Terminal 1 shows "Started QuizPlatformApplication"

### "Styles look broken"
- **Cause**: Tailwind CSS not compiled
- **Fix**: Restart frontend (`npm run dev`)

### "Questions are empty"
- **Cause**: Quiz generation still in progress
- **Fix**: Wait full 60 seconds, check backend logs

## ⏱️ Typical Timeline

- **Initial setup**: 5 minutes
- **Generate first quiz**: 30-60 seconds
- **Take quiz**: 10-15 minutes
- **See results**: Instant!

## 🎉 Success Indicators

✅ Backend shows: `Started QuizPlatformApplication in X seconds`
✅ Frontend shows: `Local: http://localhost:3000/`
✅ Browser shows: List of 4 articles
✅ Quiz generates: "Quiz Available" badge appears
✅ Quiz works: Can answer questions and see results

## 📞 Need Help?

- 📧 Email: admin@mineglobal.org
- 📚 Full docs: [README.md](README.md)
- 🐛 Bug reports: GitHub Issues

---

**Enjoy learning with MINE Quiz Platform! 🚀📚**
