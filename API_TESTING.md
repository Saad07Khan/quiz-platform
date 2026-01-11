# API Testing Guide

This guide provides examples for testing all API endpoints using curl.

## Prerequisites

- Backend server running on `http://localhost:8080`
- curl installed

## Articles Endpoints

### 1. Get All Articles

```bash
curl -X GET http://localhost:8080/api/articles
```

**Expected Response:**
```json
[
  {
    "id": 1,
    "title": "The Resource Curse: The Paradox of Weakness in Oil-Rich Countries",
    "author": "Muslim Intellectual Network",
    "publishedAt": "2024-11-30T10:00:00",
    "readingTimeMinutes": 8,
    "excerpt": "The Middle East has been a theater...",
    "hasQuiz": false,
    "createdAt": "2025-01-11T..."
  }
]
```

### 2. Get Article by ID

```bash
curl -X GET http://localhost:8080/api/articles/1
```

**Expected Response:**
```json
{
  "id": 1,
  "title": "The Resource Curse...",
  "content": "Full article content...",
  "author": "Muslim Intellectual Network",
  "publishedAt": "2024-11-30T10:00:00",
  "readingTimeMinutes": 8,
  "excerpt": "The Middle East...",
  "hasQuiz": false,
  "createdAt": "2025-01-11T..."
}
```

## Quiz Endpoints

### 3. Check if Quiz Exists

```bash
curl -X GET http://localhost:8080/api/articles/1/quiz
```

**Response if quiz doesn't exist:**
- HTTP 404 Not Found

**Response if quiz exists:**
```json
{
  "id": 1,
  "articleId": 1,
  "articleTitle": "The Resource Curse...",
  "questions": [...],
  "generatedAt": "2025-01-11T...",
  "totalQuestions": 15,
  "status": "COMPLETED"
}
```

### 4. Generate Quiz

```bash
curl -X POST http://localhost:8080/api/articles/1/quiz/generate
```

**Expected Response (takes 30-60 seconds):**
```json
{
  "id": 1,
  "articleId": 1,
  "articleTitle": "The Resource Curse...",
  "questions": [
    {
      "id": 1,
      "questionText": "What is the Resource Curse?",
      "optionA": "A natural disaster...",
      "optionB": "The paradox where resource-rich...",
      "optionC": "A type of economic sanction...",
      "optionD": "A trade agreement...",
      "correctAnswer": "B",
      "explanation": "The Resource Curse is...",
      "orderNumber": 1,
      "difficulty": "MEDIUM"
    }
    // ... 14 more questions
  ],
  "generatedAt": "2025-01-11T...",
  "totalQuestions": 15,
  "status": "COMPLETED"
}
```

### 5. Submit Quiz Answers

```bash
curl -X POST http://localhost:8080/api/articles/1/quiz/submit \
  -H "Content-Type: application/json" \
  -d '{
    "1": "B",
    "2": "A",
    "3": "C",
    "4": "D",
    "5": "A",
    "6": "B",
    "7": "C",
    "8": "A",
    "9": "B",
    "10": "D",
    "11": "A",
    "12": "C",
    "13": "B",
    "14": "A",
    "15": "D"
  }'
```

**Expected Response:**
```json
{
  "totalQuestions": 15,
  "correctAnswers": 12,
  "incorrectAnswers": 3,
  "scorePercentage": 80.0,
  "questionResults": {
    "1": {
      "questionId": 1,
      "userAnswer": "B",
      "correctAnswer": "B",
      "isCorrect": true,
      "explanation": "The Resource Curse is..."
    },
    "2": {
      "questionId": 2,
      "userAnswer": "A",
      "correctAnswer": "C",
      "isCorrect": false,
      "explanation": "Actually, the correct answer is..."
    }
    // ... results for all 15 questions
  }
}
```

## Testing Workflow

### Complete Test Flow

```bash
# 1. Get all articles
echo "=== Getting all articles ==="
curl -X GET http://localhost:8080/api/articles | jq '.'

# 2. Get specific article
echo -e "\n=== Getting article 1 ==="
curl -X GET http://localhost:8080/api/articles/1 | jq '.'

# 3. Check if quiz exists (should be 404 initially)
echo -e "\n=== Checking for existing quiz ==="
curl -X GET http://localhost:8080/api/articles/1/quiz

# 4. Generate quiz (takes 30-60 seconds)
echo -e "\n=== Generating quiz ==="
curl -X POST http://localhost:8080/api/articles/1/quiz/generate | jq '.'

# 5. Get quiz (should now exist)
echo -e "\n=== Getting generated quiz ==="
curl -X GET http://localhost:8080/api/articles/1/quiz | jq '.'

# 6. Submit quiz answers
echo -e "\n=== Submitting quiz answers ==="
curl -X POST http://localhost:8080/api/articles/1/quiz/submit \
  -H "Content-Type: application/json" \
  -d '{
    "1": "B",
    "2": "A",
    "3": "C",
    "4": "D",
    "5": "A",
    "6": "B",
    "7": "C",
    "8": "A",
    "9": "B",
    "10": "D",
    "11": "A",
    "12": "C",
    "13": "B",
    "14": "A",
    "15": "D"
  }' | jq '.'
```

## Error Cases

### Article Not Found

```bash
curl -X GET http://localhost:8080/api/articles/999
```

**Response:** HTTP 404 Not Found

### Quiz Not Yet Generated

```bash
curl -X POST http://localhost:8080/api/articles/1/quiz/submit \
  -H "Content-Type: application/json" \
  -d '{"1": "A"}'
```

**Response:** HTTP 400 Bad Request
```json
{
  "error": "Quiz not found for article: 1"
}
```

### Invalid Answer Format

```bash
curl -X POST http://localhost:8080/api/articles/1/quiz/submit \
  -H "Content-Type: application/json" \
  -d '{"invalid": "data"}'
```

**Response:** HTTP 400 Bad Request

## Testing with Different Tools

### Using Postman

1. Import collection:
   - Create new collection "MINE Quiz API"
   - Add requests for each endpoint
   - Set base URL: `http://localhost:8080/api`

2. Environment variables:
   - `baseUrl`: `http://localhost:8080/api`
   - `articleId`: `1`

3. Example request:
   ```
   GET {{baseUrl}}/articles/{{articleId}}
   ```

### Using HTTPie

```bash
# Get articles
http GET localhost:8080/api/articles

# Generate quiz
http POST localhost:8080/api/articles/1/quiz/generate

# Submit quiz
http POST localhost:8080/api/articles/1/quiz/submit \
  1=B 2=A 3=C 4=D 5=A 6=B 7=C 8=A 9=B 10=D \
  11=A 12=C 13=B 14=A 15=D
```

### Using JavaScript (Browser Console)

```javascript
// Get all articles
fetch('http://localhost:8080/api/articles')
  .then(r => r.json())
  .then(console.log);

// Generate quiz
fetch('http://localhost:8080/api/articles/1/quiz/generate', {
  method: 'POST'
})
  .then(r => r.json())
  .then(console.log);

// Submit quiz
fetch('http://localhost:8080/api/articles/1/quiz/submit', {
  method: 'POST',
  headers: {'Content-Type': 'application/json'},
  body: JSON.stringify({
    "1": "B", "2": "A", "3": "C", "4": "D", "5": "A",
    "6": "B", "7": "C", "8": "A", "9": "B", "10": "D",
    "11": "A", "12": "C", "13": "B", "14": "A", "15": "D"
  })
})
  .then(r => r.json())
  .then(console.log);
```

## Performance Testing

### Generate Quizzes for All Articles

```bash
for i in {1..4}; do
  echo "Generating quiz for article $i..."
  curl -X POST http://localhost:8080/api/articles/$i/quiz/generate
  echo ""
  sleep 2
done
```

### Measure Response Time

```bash
time curl -X GET http://localhost:8080/api/articles
```

## Database Verification

Access H2 Console:
1. Open browser: `http://localhost:8080/h2-console`
2. JDBC URL: `jdbc:h2:mem:quizdb`
3. Username: `sa`
4. Password: (leave empty)

**SQL Queries:**

```sql
-- Check articles
SELECT * FROM articles;

-- Check quizzes
SELECT * FROM quizzes;

-- Check questions
SELECT * FROM questions WHERE quiz_id = 1;

-- Check quiz statistics
SELECT 
  a.title,
  q.total_questions,
  q.status,
  q.generated_at
FROM articles a
LEFT JOIN quizzes q ON a.id = q.article_id;
```

## Common Issues

### 1. CORS Error
**Problem:** Browser blocks request
**Solution:** Backend CORS is configured for localhost:3000

### 2. Connection Refused
**Problem:** Backend not running
**Solution:** Start backend with `mvn spring-boot:run`

### 3. 500 Internal Server Error
**Problem:** Gemini API key not set
**Solution:** Set environment variable `GEMINI_API_KEY`

### 4. Quiz Generation Timeout
**Problem:** Gemini API slow response
**Solution:** Wait 30-60 seconds, retry if needed

## Tips

1. **Pretty Print JSON:** Pipe to `jq '.'`
2. **Save Response:** `curl ... > response.json`
3. **View Headers:** Add `-v` flag
4. **Follow Redirects:** Add `-L` flag
5. **Ignore SSL:** Add `-k` flag (dev only)

---

**Happy Testing! 🚀**
