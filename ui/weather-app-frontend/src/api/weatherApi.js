import axios from 'axios';

const API = axios.create({
  baseURL: process.env.REACT_APP_API_BASE_URL,
});

export const weatherApi = {
  fetchAndStore: (city) => API.post(`/fetch?city=${city}`),
  getLatest: (city) => API.get(`/latest?city=${city}`),
  getHistory: (city) => API.get(`/history?city=${city}`),
  getCompare: (c1, c2) => API.get(`/compare?city1=${c1}&city2=${c2}`),
  getCities: () => API.get('/cities'),
  checkHealth: () => API.get('/health'),
};