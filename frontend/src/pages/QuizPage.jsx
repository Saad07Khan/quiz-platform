import { useState, useEffect } from 'react';
import { useParams, Link } from 'react-router-dom';
import { quizAPI, articlesAPI } from '../services/api';

function QuizPage() {
  const { id } = useParams();
  const [quiz, setQuiz] = useState(null);
  const [article, setArticle] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [currentQuestion, setCurrentQuestion] = useState(0);
  const [answers, setAnswers] = useState({});
  const [showResults, setShowResults] = useState(false);
  const [results, setResults] = useState(null);
  const [submitting, setSubmitting] = useState(false);

  useEffect(() => {
    loadQuizAndArticle();
  }, [id]);

  const loadQuizAndArticle = async () => {
    try {
      setLoading(true);
      const [quizResponse, articleResponse] = await Promise.all([
        quizAPI.getQuiz(id),
        articlesAPI.getById(id)
      ]);
      setQuiz(quizResponse.data);
      setArticle(articleResponse.data);
      setError(null);
    } catch (err) {
      console.error('Failed to load quiz:', err);
      setError('Quiz not found or not yet generated');
    } finally {
      setLoading(false);
    }
  };

  const handleAnswerSelect = (questionId, answer) => {
    setAnswers({
      ...answers,
      [questionId]: answer
    });
  };

  const handleNext = () => {
    if (currentQuestion < quiz.questions.length - 1) {
      setCurrentQuestion(currentQuestion + 1);
    }
  };

  const handlePrevious = () => {
    if (currentQuestion > 0) {
      setCurrentQuestion(currentQuestion - 1);
    }
  };

  const handleSubmit = async () => {
    // Check if all questions are answered
    const unanswered = quiz.questions.filter(q => !answers[q.id]);
    if (unanswered.length > 0) {
      if (!window.confirm(`You have ${unanswered.length} unanswered question(s). Submit anyway?`)) {
        return;
      }
    }

    try {
      setSubmitting(true);
      const response = await quizAPI.submitQuiz(id, answers);
      setResults(response.data);
      setShowResults(true);
      window.scrollTo(0, 0);
    } catch (err) {
      console.error('Failed to submit quiz:', err);
      setError('Failed to submit quiz. Please try again.');
    } finally {
      setSubmitting(false);
    }
  };

  const getProgressPercentage = () => {
    const answeredCount = Object.keys(answers).length;
    return (answeredCount / quiz.questions.length) * 100;
  };

  const resetQuiz = () => {
    setAnswers({});
    setCurrentQuestion(0);
    setShowResults(false);
    setResults(null);
    window.scrollTo(0, 0);
  };

  if (loading) {
    return (
      <div className="flex justify-center items-center min-h-[400px]">
        <div className="text-center">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary-600 mx-auto"></div>
          <p className="mt-4 text-gray-600">Loading quiz...</p>
        </div>
      </div>
    );
  }

  if (error || !quiz || quiz.status !== 'COMPLETED') {
    return (
      <div className="max-w-4xl mx-auto">
        <div className="bg-red-50 border border-red-200 rounded-lg p-4 text-red-700">
          {error || 'Quiz is not available'}
        </div>
        <Link to={`/article/${id}`} className="mt-4 inline-block text-primary-600 hover:text-primary-700">
          ← Back to article
        </Link>
      </div>
    );
  }

  // Results View
  if (showResults && results) {
    return (
      <div className="max-w-4xl mx-auto">
        <Link 
          to={`/article/${id}`}
          className="inline-flex items-center text-primary-600 hover:text-primary-700 mb-6"
        >
          <svg className="w-5 h-5 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
            <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M15 19l-7-7 7-7" />
          </svg>
          Back to article
        </Link>

        <div className="card p-8 mb-6">
          <h1 className="text-3xl font-bold text-gray-900 mb-6">Quiz Results</h1>
          
          {/* Score Summary */}
          <div className="bg-primary-50 rounded-lg p-6 mb-8">
            <div className="text-center">
              <div className="text-6xl font-bold text-primary-600 mb-2">
                {results.scorePercentage}%
              </div>
              <p className="text-lg text-gray-700">
                {results.correctAnswers} out of {results.totalQuestions} correct
              </p>
              <div className="mt-4">
                {results.scorePercentage >= 80 ? (
                  <span className="px-4 py-2 bg-green-100 text-green-800 rounded-full font-medium">
                    Excellent! 🎉
                  </span>
                ) : results.scorePercentage >= 60 ? (
                  <span className="px-4 py-2 bg-blue-100 text-blue-800 rounded-full font-medium">
                    Good job! 👍
                  </span>
                ) : (
                  <span className="px-4 py-2 bg-yellow-100 text-yellow-800 rounded-full font-medium">
                    Keep learning! 📚
                  </span>
                )}
              </div>
            </div>
          </div>

          {/* Detailed Results */}
          <div className="space-y-6">
            <h2 className="text-2xl font-bold text-gray-900">Review Your Answers</h2>
            
            {quiz.questions.map((question, index) => {
              const questionResult = results.questionResults[question.id];
              const isCorrect = questionResult?.isCorrect;
              
              return (
                <div 
                  key={question.id}
                  className={`border rounded-lg p-6 ${
                    isCorrect ? 'border-green-200 bg-green-50' : 'border-red-200 bg-red-50'
                  }`}
                >
                  <div className="flex items-start justify-between mb-4">
                    <h3 className="text-lg font-semibold text-gray-900">
                      Question {index + 1}
                    </h3>
                    <span className={`px-3 py-1 rounded-full text-sm font-medium ${
                      isCorrect ? 'bg-green-200 text-green-800' : 'bg-red-200 text-red-800'
                    }`}>
                      {isCorrect ? '✓ Correct' : '✗ Incorrect'}
                    </span>
                  </div>
                  
                  <p className="text-gray-800 mb-4">{question.questionText}</p>
                  
                  <div className="space-y-2 mb-4">
                    {['A', 'B', 'C', 'D'].map(option => {
                      const isUserAnswer = questionResult?.userAnswer === option;
                      const isCorrectAnswer = question.correctAnswer === option;
                      
                      return (
                        <div 
                          key={option}
                          className={`p-3 rounded border ${
                            isCorrectAnswer 
                              ? 'border-green-500 bg-green-100' 
                              : isUserAnswer 
                                ? 'border-red-500 bg-red-100' 
                                : 'border-gray-200'
                          }`}
                        >
                          <span className="font-medium">{option}.</span> {question[`option${option}`]}
                          {isCorrectAnswer && <span className="ml-2 text-green-700">✓</span>}
                          {isUserAnswer && !isCorrectAnswer && <span className="ml-2 text-red-700">Your answer</span>}
                        </div>
                      );
                    })}
                  </div>
                  
                  {question.explanation && (
                    <div className="bg-white rounded p-4 border border-gray-200">
                      <p className="text-sm font-semibold text-gray-700 mb-1">Explanation:</p>
                      <p className="text-sm text-gray-600">{question.explanation}</p>
                    </div>
                  )}
                </div>
              );
            })}
          </div>

          {/* Action Buttons */}
          <div className="mt-8 flex gap-4">
            <button
              onClick={resetQuiz}
              className="btn-primary"
            >
              Retake Quiz
            </button>
            <Link
              to={`/article/${id}`}
              className="btn-secondary"
            >
              Back to Article
            </Link>
          </div>
        </div>
      </div>
    );
  }

  // Quiz Taking View
  const question = quiz.questions[currentQuestion];
  const userAnswer = answers[question.id];

  return (
    <div className="max-w-4xl mx-auto">
      <Link 
        to={`/article/${id}`}
        className="inline-flex items-center text-primary-600 hover:text-primary-700 mb-6"
      >
        <svg className="w-5 h-5 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M15 19l-7-7 7-7" />
        </svg>
        Back to article
      </Link>

      {/* Progress Bar */}
      <div className="mb-6">
        <div className="flex justify-between items-center mb-2">
          <span className="text-sm font-medium text-gray-700">
            Question {currentQuestion + 1} of {quiz.questions.length}
          </span>
          <span className="text-sm text-gray-600">
            {Object.keys(answers).length} / {quiz.questions.length} answered
          </span>
        </div>
        <div className="w-full bg-gray-200 rounded-full h-2">
          <div 
            className="bg-primary-600 h-2 rounded-full transition-all duration-300"
            style={{ width: `${getProgressPercentage()}%` }}
          ></div>
        </div>
      </div>

      {/* Quiz Header */}
      <div className="card p-6 mb-6">
        <h1 className="text-2xl font-bold text-gray-900 mb-2">{article?.title}</h1>
        <p className="text-gray-600">Quiz - {quiz.totalQuestions} Questions</p>
      </div>

      {/* Question Card */}
      <div className="card p-8 mb-6">
        <div className="mb-6">
          <span className="inline-block px-3 py-1 bg-gray-100 text-gray-600 text-sm rounded-full mb-4">
            {question.difficulty}
          </span>
          <h2 className="text-2xl font-semibold text-gray-900">
            {question.questionText}
          </h2>
        </div>

        <div className="space-y-3">
          {['A', 'B', 'C', 'D'].map(option => (
            <button
              key={option}
              onClick={() => handleAnswerSelect(question.id, option)}
              className={`w-full text-left p-4 rounded-lg border-2 transition-all ${
                userAnswer === option
                  ? 'border-primary-500 bg-primary-50'
                  : 'border-gray-200 hover:border-primary-300 hover:bg-gray-50'
              }`}
            >
              <span className="font-semibold text-gray-900">{option}.</span>{' '}
              <span className="text-gray-700">{question[`option${option}`]}</span>
            </button>
          ))}
        </div>
      </div>

      {/* Navigation Buttons */}
      <div className="flex justify-between items-center">
        <button
          onClick={handlePrevious}
          disabled={currentQuestion === 0}
          className="btn-secondary disabled:opacity-50 disabled:cursor-not-allowed"
        >
          ← Previous
        </button>

        <div className="flex gap-1">
          {quiz.questions.map((_, index) => (
            <button
              key={index}
              onClick={() => setCurrentQuestion(index)}
              className={`w-8 h-8 rounded ${
                index === currentQuestion
                  ? 'bg-primary-600 text-white'
                  : answers[quiz.questions[index].id]
                    ? 'bg-primary-200 text-primary-800'
                    : 'bg-gray-200 text-gray-600'
              }`}
            >
              {index + 1}
            </button>
          ))}
        </div>

        {currentQuestion === quiz.questions.length - 1 ? (
          <button
            onClick={handleSubmit}
            disabled={submitting}
            className="btn-primary disabled:opacity-50 disabled:cursor-not-allowed"
          >
            {submitting ? 'Submitting...' : 'Submit Quiz →'}
          </button>
        ) : (
          <button
            onClick={handleNext}
            className="btn-primary"
          >
            Next →
          </button>
        )}
      </div>
    </div>
  );
}

export default QuizPage;
