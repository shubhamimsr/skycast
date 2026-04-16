import React, { useState } from 'react';
import { useWeather } from '../../context/WeatherContext';
import { weatherApi } from '../../api/weatherApi';
import { Search } from 'lucide-react';

const SearchBar = () => {
  const [input, setInput] = useState('');
  const { dispatch } = useWeather();

  const handleSearch = async (e) => {
    e.preventDefault();
    if (!input) return;
    dispatch({ type: 'SET_LOADING', payload: true });
    try {
      await weatherApi.fetchAndStore(input);
      const res = await weatherApi.getLatest(input);
      dispatch({ type: 'SET_WEATHER', payload: res.data });
      setInput('');
      // console.log(res);
    } catch (err) {
      dispatch({ type: 'SET_ERROR', payload: err.response?.data?.message || "City not found" });
    }
  };

  return (
    <form onSubmit={handleSearch} className="position-relative mb-5">
      <input
        type="text"
        className="form-control form-control-lg glass-card text-white ps-4" // Added text-white
        style={{ 
          background: 'rgba(255,255,255,0.05)', 
          borderRadius: '50px',
          color: 'white' // Extra insurance
        }}
        placeholder="Search for a city..."
        value={input}
        onChange={(e) => setInput(e.target.value)}
      />
      <button className="btn position-absolute top-50 end-0 translate-middle-y me-2 text-white" type="submit">
        <Search />
      </button>
    </form>
  );
};

export default SearchBar;