import axios from 'axios';

const API_BASE_URL = import.meta.env.VITE_API_URL || 'http://localhost:8081/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Articles API
export const articlesAPI = {
  getAll: () => api.get('/articles'),
  getById: (id) => api.get(`/articles/${id}`),
};

// Quiz API
export const quizAPI = {
  getQuiz: (articleId) => api.get(`/articles/${articleId}/quiz`),
  generateQuiz: (articleId) => api.post(`/articles/${articleId}/quiz/generate`),
  submitQuiz: (articleId, answers) => api.post(`/articles/${articleId}/quiz/submit`, answers),
};

export default api;
