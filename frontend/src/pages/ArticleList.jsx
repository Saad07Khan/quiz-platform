import { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { articlesAPI } from '../services/api';

function ArticleList() {
  const [articles, setArticles] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    loadArticles();
  }, []);

  const loadArticles = async () => {
    try {
      setLoading(true);
      const response = await articlesAPI.getAll();
      setArticles(response.data);
      setError(null);
    } catch (err) {
      console.error('Failed to load articles:', err);
      setError('Failed to load articles. Please try again later.');
    } finally {
      setLoading(false);
    }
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
          <p className="mt-4 text-gray-600">Loading articles...</p>
        </div>
      </div>
    );
  }

  if (error) {
    return (
      <div className="max-w-2xl mx-auto">
        <div className="bg-red-50 border border-red-200 rounded-lg p-4 text-red-700">
          {error}
        </div>
      </div>
    );
  }

  return (
    <div className="max-w-4xl mx-auto">
      <div className="mb-8">
        <h1 className="text-4xl font-bold text-gray-900 mb-2">
          Articles
        </h1>
        <p className="text-gray-600">
          Intellectually empowering Muslims through knowledge
        </p>
      </div>

      <div className="space-y-6">
        {articles.map((article) => (
          <Link 
            key={article.id} 
            to={`/article/${article.id}`}
            className="block"
          >
            <div className="card p-6 hover:border-primary-300 border border-transparent">
              <div className="flex items-start justify-between mb-3">
                <h2 className="text-2xl font-semibold text-gray-900 hover:text-primary-600 transition-colors">
                  {article.title}
                </h2>
                {article.hasQuiz && (
                  <span className="ml-4 px-3 py-1 bg-primary-100 text-primary-700 text-sm font-medium rounded-full flex-shrink-0">
                    Quiz Available
                  </span>
                )}
              </div>
              
              <p className="text-gray-600 mb-4 line-clamp-3">
                {article.excerpt}
              </p>
              
              <div className="flex items-center text-sm text-gray-500 space-x-4">
                <span>{article.author}</span>
                <span>•</span>
                <span>{formatDate(article.publishedAt)}</span>
                {article.readingTimeMinutes && (
                  <>
                    <span>•</span>
                    <span>{article.readingTimeMinutes} min read</span>
                  </>
                )}
              </div>
            </div>
          </Link>
        ))}
      </div>
    </div>
  );
}

export default ArticleList;
