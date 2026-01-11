# MINE Quiz Platform - MVP

A full-stack quiz generation platform for Muslim Intellectual Network for Empowerment (MINE) articles. This MVP features AI-powered quiz generation using Google Gemini API (free tier).

## 🎯 Features

- **Article Management**: Browse and read articles from MINE Substack
- **AI Quiz Generation**: Automatically generate 15 questions per article using Google Gemini
- **Interactive Quiz Interface**: Take quizzes with real-time progress tracking
- **Detailed Results**: Get instant feedback with explanations for each answer
- **Responsive Design**: Works seamlessly on desktop and mobile devices
- **Edge Case Handling**: Loading states, error handling, quiz caching

## 🏗️ Tech Stack

### Backend
- **Spring Boot 3.2.1** - Java framework
- **H2 Database** - In-memory database (easily switchable to PostgreSQL)
- **Google Gemini API** - Free AI for quiz generation
- **Maven** - Dependency management

### Frontend
- **React 18** - UI framework
- **Vite** - Build tool
- **React Router** - Navigation
- **Tailwind CSS** - Styling
- **Axios** - HTTP client

## 📋 Prerequisites

- **Java 17** or higher
- **Node.js 18** or higher
- **Maven 3.6** or higher
- **Google Gemini API Key** (FREE - see setup below)

## 🚀 Quick Start

### 1. Get Free Google Gemini API Key

1. Visit [Google AI Studio](https://makersuite.google.com/app/apikey)
2. Sign in with your Google account
3. Click "Create API Key"
4. Copy your API key

**Note**: Gemini offers 60 requests/minute for FREE - perfect for this MVP!

### 2. Backend Setup

```bash
cd backend

# Set your Gemini API key as environment variable
export GEMINI_API_KEY=your-api-key-here

# On Windows:
# set GEMINI_API_KEY=your-api-key-here

# Build and run
mvn clean install
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

**Alternative**: Add API key to `application.properties`:
```properties
gemini.api.key=your-api-key-here
```

### 3. Frontend Setup

```bash
cd frontend

# Install dependencies
npm install

# Copy environment template
cp .env.example .env

# Start development server
npm run dev
```

The frontend will start on `http://localhost:3000`

## 📁 Project Structure

```
substack-quiz-mvp/
├── backend/
│   ├── src/main/java/com/mine/quiz/
│   │   ├── model/           # Entity classes (Article, Quiz, Question)
│   │   ├── repository/      # JPA repositories
│   │   ├── service/         # Business logic
│   │   ├── controller/      # REST endpoints
│   │   ├── dto/             # Data transfer objects
│   │   └── config/          # Configuration classes
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
│
└── frontend/
    ├── src/
    │   ├── components/      # Reusable components
    │   ├── pages/           # Page components
    │   ├── services/        # API services
    │   ├── App.jsx          # Main app component
    │   └── main.jsx         # Entry point
    ├── package.json
    └── vite.config.js
```

## 🔌 API Endpoints

### Articles
- `GET /api/articles` - Get all articles
- `GET /api/articles/{id}` - Get article by ID

### Quiz
- `GET /api/articles/{id}/quiz` - Get quiz for article
- `POST /api/articles/{id}/quiz/generate` - Generate new quiz
- `POST /api/articles/{id}/quiz/submit` - Submit quiz answers

## 💡 How It Works

### Quiz Generation Flow

1. **User clicks "Generate Quiz"** on article page
2. **Backend receives request** → Creates quiz with GENERATING status
3. **AI Service calls Gemini API** with article content and prompt
4. **Gemini generates 15 questions** in JSON format
5. **Backend parses and saves** questions to database
6. **Quiz status updated** to COMPLETED
7. **User can take quiz** → Navigate to quiz page

### Quiz Taking Flow

1. **Load quiz questions** from database
2. **User answers questions** one by one
3. **Progress tracked** in real-time
4. **Submit answers** to backend
5. **Backend evaluates** answers
6. **Display results** with explanations

## 🎨 Features in Detail

### Article List Page
- Display all MINE articles
- Show quiz availability badge
- Reading time estimation
- Responsive card layout

### Article Detail Page
- Full article content
- Generate quiz button
- Quiz status indicators:
  - Not generated
  - Generating (with loading spinner)
  - Ready (take quiz button)
  - Failed (retry button)

### Quiz Page
- Progress bar
- Question navigation
- Answer selection
- Mini question navigator
- Submit with confirmation

### Results Page
- Score percentage
- Detailed review
- Color-coded answers (green/red)
- Explanations for each question
- Retake quiz option

## 🛡️ Edge Cases Handled

✅ **Loading States**: Spinners for all async operations
✅ **Error Handling**: User-friendly error messages
✅ **Quiz Caching**: Don't regenerate existing quizzes
✅ **Partial Submissions**: Warning for unanswered questions
✅ **API Failures**: Retry mechanisms
✅ **Network Issues**: Graceful degradation
✅ **Concurrent Requests**: Proper state management

## 🔧 Configuration

### Backend Configuration

**Database** (application.properties):
```properties
# Switch to PostgreSQL
# spring.datasource.url=jdbc:postgresql://localhost:5432/quizdb
# spring.datasource.username=postgres
# spring.datasource.password=your-password
```

**CORS**:
```properties
cors.allowed.origins=http://localhost:3000,http://localhost:5173
```

### Frontend Configuration

**.env**:
```bash
VITE_API_URL=http://localhost:8080/api
```

## 📊 Database Schema

### Articles Table
```sql
- id (PRIMARY KEY)
- title (VARCHAR 500)
- content (TEXT)
- author (VARCHAR 200)
- published_at (TIMESTAMP)
- reading_time_minutes (INT)
- excerpt (VARCHAR 1000)
- created_at (TIMESTAMP)
```

### Quizzes Table
```sql
- id (PRIMARY KEY)
- article_id (FOREIGN KEY)
- generated_at (TIMESTAMP)
- total_questions (INT)
- status (ENUM: PENDING, GENERATING, COMPLETED, FAILED)
- error_message (VARCHAR 1000)
```

### Questions Table
```sql
- id (PRIMARY KEY)
- quiz_id (FOREIGN KEY)
- question_text (TEXT)
- option_a, option_b, option_c, option_d (VARCHAR 500)
- correct_answer (CHAR 1)
- explanation (TEXT)
- order_number (INT)
- difficulty (ENUM: EASY, MEDIUM, HARD)
```

## 🧪 Testing

### Test API Endpoints

```bash
# Get all articles
curl http://localhost:8080/api/articles

# Get article by ID
curl http://localhost:8080/api/articles/1

# Generate quiz
curl -X POST http://localhost:8080/api/articles/1/quiz/generate

# Get quiz
curl http://localhost:8080/api/articles/1/quiz

# Submit quiz
curl -X POST http://localhost:8080/api/articles/1/quiz/submit \
  -H "Content-Type: application/json" \
  -d '{"1": "A", "2": "B", "3": "C"}'
```

## 🚀 Deployment

### Backend (Railway/Render)

1. Create account on [Railway](https://railway.app) or [Render](https://render.com)
2. Connect GitHub repository
3. Set environment variable: `GEMINI_API_KEY`
4. Deploy!

### Frontend (Vercel/Netlify)

1. Create account on [Vercel](https://vercel.com) or [Netlify](https://netlify.com)
2. Connect GitHub repository
3. Set environment variable: `VITE_API_URL`
4. Deploy!

## 📝 Sample Articles Included

1. **The Resource Curse** - Economics and political science
2. **The Return of the Polymath** - Education and knowledge
3. **Nonlinearity in Systems** - Systems thinking
4. **Al-Khwarizmi** - History and mathematics

## 🔮 Future Enhancements

- [ ] User authentication
- [ ] Save quiz attempts history
- [ ] Leaderboards
- [ ] Timed quizzes
- [ ] Question difficulty filtering
- [ ] Article search and filtering
- [ ] PDF quiz export
- [ ] Social sharing
- [ ] Multiple quiz attempts tracking
- [ ] Admin panel for article management

## 🤝 Contributing

1. Fork the repository
2. Create feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open Pull Request

## 📄 License

This project is part of the Muslim Intellectual Network for Empowerment (MINE) initiative.

## 🙏 Acknowledgments

- **MINE Team** - For the excellent articles
- **Google Gemini** - For free AI API
- **Spring Boot & React** - For amazing frameworks

## 📞 Support

For issues or questions:
- Email: admin@mineglobal.org
- Substack: https://mineglobal.substack.com

---

**Built with ❤️ for the Muslim Community**
