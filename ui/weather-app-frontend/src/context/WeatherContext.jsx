import React, { createContext, useReducer, useContext } from 'react';

const WeatherContext = createContext();

const initialState = {
  currentWeather: null,
  unit: 'C',
  loading: false,
  error: null,
  theme: 'Clear'
};

function weatherReducer(state, action) {
  switch (action.type) {
    case 'SET_WEATHER':
      return { ...state, currentWeather: action.payload, theme: action.payload.weatherMain, error: null, loading: false };
    case 'SET_LOADING':
      return { ...state, loading: action.payload };
    case 'SET_ERROR':
      return { ...state, error: action.payload, loading: false };
    case 'TOGGLE_UNIT':
      return { ...state, unit: state.unit === 'C' ? 'F' : 'C' };
    default:
      return state;
  }
}

export const WeatherProvider = ({ children }) => {
  const [state, dispatch] = useReducer(weatherReducer, initialState);
  return (
    <WeatherContext.Provider value={{ state, dispatch }}>
      {children}
    </WeatherContext.Provider>
  );
};

export const useWeather = () => useContext(WeatherContext);