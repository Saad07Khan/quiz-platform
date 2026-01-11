import { useState, useEffect } from 'react';
import { useParams, useNavigate, Link } from 'react-router-dom';
import { articlesAPI, quizAPI } from '../services/api';

function ArticleDetail() {
  const { id } = useParams();
  const navigate = useNavigate();
  const [article, setArticle] = useState(null);
  const [quizStatus, setQuizStatus] = useState(null);
  const [loading, setLoading] = useState(true);
  const [generatingQuiz, setGeneratingQuiz] = useState(false);
  const [error, setError] = useState(null);

  useEffect(() => {
    loadArticle();
    checkQuizStatus();
  }, [id]);

  const loadArticle = async () => {
    try {
      setLoading(true);
      const response = await articlesAPI.getById(id);
      setArticle(response.data);
      setError(null);
    } catch (err) {
      console.error('Failed to load article:', err);
      setError('Article not found');
    } finally {
      setLoading(false);
    }
  };

  const checkQuizStatus = async () => {
    try {
      const response = await quizAPI.getQuiz(id);
      setQuizStatus(response.data);
    } catch (err) {
      // Quiz doesn't exist yet, which is fine
      setQuizStatus(null);
    }
  };

  const handleGenerateQuiz = async () => {
    try {
      setGeneratingQuiz(true);
      setError(null);
      const response = await quizAPI.generateQuiz(id);
      setQuizStatus(response.data);
      
      if (response.data.status === 'COMPLETED') {
        // Navigate to quiz page
        navigate(`/article/${id}/quiz`);
      }
    } catch (err) {
      console.error('Failed to generate quiz:', err);
      setError('Failed to generate quiz. Please try again.');
    } finally {
      setGeneratingQuiz(false);
    }
  };

  const handleTakeQuiz = () => {
    navigate(`/article/${id}/quiz`);
  };

  const formatDate = (dateString) => {
    const date = new Date(dateString);
    return date.toLocaleDateString('en-US', { 
      year: 'numeric', 
      month: 'long', 
      day: 'numeric' 
    });
  };

  if (loading) {
    return (
      <div className="flex justify-center items-center min-h-[400px]">
        <div className="text-center">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary-600 mx-auto"></div>
          <p className="mt-4 text-gray-600">Loading article...</p>
        </div>
      </div>
    );
  }

  if (error && !article) {
    return (
      <div className="max-w-4xl mx-auto">
        <div className="bg-red-50 border border-red-200 rounded-lg p-4 text-red-700">
          {error}
        </div>
        <Link to="/" className="mt-4 inline-block text-primary-600 hover:text-primary-700">
          ← Back to articles
        </Link>
      </div>
    );
  }

  return (
    <div className="max-w-4xl mx-auto">
      {/* Back Button */}
      <Link 
        to="/" 
        className="inline-flex items-center text-primary-600 hover:text-primary-700 mb-6"
      >
        <svg className="w-5 h-5 mr-2" fill="none" stroke="currentColor" viewBox="0 0 24 24">
          <path strokeLinecap="round" strokeLinejoin="round" strokeWidth={2} d="M15 19l-7-7 7-7" />
        </svg>
        Back to articles
      </Link>

      {/* Article Header */}
      <article className="card p-8 mb-6">
        <h1 className="text-4xl font-bold text-gray-900 mb-4">
          {article.title}
        </h1>
        
        <div className="flex items-center text-sm text-gray-600 space-x-4 mb-6 pb-6 border-b">
          <span className="font-medium">{article.author}</span>
          <span>•</span>
          <span>{formatDate(article.publishedAt)}</span>
          {article.readingTimeMinutes && (
            <>
              <span>•</span>
              <span>{article.readingTimeMinutes} min read</span>
            </>
          )}
        </div>

        {/* Article Content */}
        <div className="prose prose-lg max-w-none">
          {article.content.split('\n\n').map((paragraph, index) => (
            <p key={index} className="mb-4 text-gray-700 leading-relaxed whitespace-pre-wrap">
              {paragraph}
            </p>
          ))}
        </div>
      </article>

      {/* Quiz Section */}
      <div className="card p-6">
        <h2 className="text-2xl font-bold text-gray-900 mb-4">Test Your Knowledge</h2>
        
        {error && (
          <div className="bg-red-50 border border-red-200 rounded-lg p-4 text-red-700 mb-4">
            {error}
          </div>
        )}

        {quizStatus?.status === 'COMPLETED' ? (
          <div>
            <p className="text-gray-600 mb-4">
              A quiz with {quizStatus.totalQuestions} questions is available for this article.
            </p>
            <button
              onClick={handleTakeQuiz}
              className="btn-primary"
            >
              Take Quiz →
            </button>
          </div>
        ) : quizStatus?.status === 'GENERATING' ? (
          <div className="text-center py-8">
            <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary-600 mx-auto mb-4"></div>
            <p className="text-gray-600">Generating quiz questions...</p>
            <p className="text-sm text-gray-500 mt-2">This may take 30-60 seconds</p>
          </div>
        ) : quizStatus?.status === 'FAILED' ? (
          <div>
            <div className="bg-yellow-50 border border-yellow-200 rounded-lg p-4 text-yellow-700 mb-4">
              Quiz generation failed. Please try again.
            </div>
            <button
              onClick={handleGenerateQuiz}
              disabled={generatingQuiz}
              className="btn-primary disabled:opacity-50 disabled:cursor-not-allowed"
            >
              Retry Quiz Generation
            </button>
          </div>
        ) : generatingQuiz ? (
          <div className="text-center py-8">
            <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-primary-600 mx-auto mb-4"></div>
            <p className="text-gray-600">Generating quiz questions...</p>
            <p className="text-sm text-gray-500 mt-2">
              Our AI is creating 15 questions based on this article. This may take 30-60 seconds.
            </p>
          </div>
        ) : (
          <div>
            <p className="text-gray-600 mb-4">
              Test your understanding of this article with an AI-generated quiz.
            </p>
            <button
              onClick={handleGenerateQuiz}
              className="btn-primary"
            >
              Generate Quiz
            </button>
          </div>
        )}
      </div>
    </div>
  );
}

export default ArticleDetail;
