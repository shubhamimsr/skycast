import React from 'react';
import { useWeather } from './context/WeatherContext';
import WeatherBackground from './components/animations/WeatherBackground';
import SearchBar from './components/weather/SearchBar';
import WeatherCard from './components/weather/WeatherCard';
import UnitToggle from './components/common/UnitToggle';

// Custom CSS for animations and layout
import './styles/animations.css';

function App() {
  const { state } = useWeather();

  return (
    <div className="container-fluid min-vh-100 py-4 py-md-5 px-3 px-md-4 position-relative overflow-hidden">
      
      {/* 1. Full-screen Weather Background Animation */}
      {/* Responds to state.theme (e.g., 'Rain', 'Snow', 'Clear', 'Clouds') */}
      <WeatherBackground condition={state.theme} />

      <div className="container" style={{ maxWidth: '950px' }}>
        
        {/* 2. Top Navigation / Header */}
        <header className="d-flex justify-content-between align-items-center mb-5 mt-2">
          <div className="brand-logo">
            <h1 className="fw-bold mb-0 text-white display-5" style={{ letterSpacing: '-3px' }}>
              SkyCast<span className="text-info">.</span>
            </h1>
            <p className="text-white-50 small mb-0 d-none d-sm-block">Real-time Atmospheric Insights</p>
          </div>

          {/* Animated Toggle for °C / °F */}
          <UnitToggle />
        </header>

        {/* 3. Search Bar Section */}
        <section className="row justify-content-center mb-5">
          <div className="col-12 col-lg-10">
            <SearchBar />
          </div>
        </section>

        {/* 4. Main Content Area */}
        <main className="row justify-content-center">
          <div className="col-12">

            {/* LOADING STATE: Shown during API Fetch */}
            {state.loading && (
              <div className="text-center py-5 mt-4">
                <div 
                  className="spinner-grow text-info mb-3" 
                  role="status" 
                  style={{ width: '3.5rem', height: '3.5rem', backgroundColor: 'rgba(255,255,255,0.2)' }}
                >
                  <span className="visually-hidden">Loading...</span>
                </div>
                <h4 className="text-white fw-light animate-pulse">Syncing with satellites...</h4>
              </div>
            )}

            {/* ERROR STATE: Shown if city not found or backend is down */}
            {state.error && !state.loading && (
              <div className="row justify-content-center">
                <div className="col-md-8">
                  <div className="alert glass-card border-0 text-white text-center shadow-lg py-4">
                    <span className="display-6 d-block mb-2">📍</span>
                    <h5 className="mb-1 text-danger">Oops! Something went wrong</h5>
                    <p className="mb-0 opacity-75">{state.error}</p>
                  </div>
                </div>
              </div>
            )}

            {/* WEATHER DATA STATE: The Main Dashboard */}
            {state.currentWeather && !state.loading && (
              <WeatherCard data={state.currentWeather} />
            )}

            {/* EMPTY STATE: Shown on first load before any search */}
            {!state.currentWeather && !state.loading && !state.error && (
              <div className="text-center py-5 mt-4">
                <div className="glass-card p-5 d-inline-block shadow-lg">
                  <div className="display-4 mb-3">🌍</div>
                  <h2 className="fw-light text-white mb-3">Welcome to SkyCast</h2>
                  <p className="text-white-50 mx-auto" style={{ maxWidth: '400px' }}>
                    Type a city name (like "Mumbai", "London", or "New York") in the search bar above 
                    to see live weather animations and detailed metrics.
                  </p>
                </div>
              </div>
            )}

          </div>
        </main>

            {/* right bottom water-mark */}
        <div className="position-fixed bottom-0 end-0 m-4 d-none d-md-block" style={{ zIndex: 1000 }}>
          <p className="mb-0 text-white-50 fw-light" style={{ letterSpacing: '6px', fontSize: '0.7rem', transform: 'rotate(0deg)', transformOrigin: 'right bottom' }}>
            iMSR
          </p>
        </div>

        {/* 5. Simple Footer */}
        {/* <footer className="text-center mt-5 pt-5 pb-3">
          <p className="text-white-50 small opacity-50">
            Data sourced via Spring Boot API &bull; Powered by OpenWeather
          </p>
        </footer> */}
        <footer className="text-center mt-auto py-5">
          <div className="opacity-50">
            <hr className="mx-auto mb-4" style={{ width: '50px', borderTop: '2px solid white' }} />
            <h6 className="fw-bold text-white mb-1" style={{ letterSpacing: '8px', marginLeft: '8px' }}>iMSR</h6>
            <p className="x-small text-uppercase text-white-50" style={{ fontSize: '10px', letterSpacing: '2px' }}>
              Weather Systems © 2026
            </p>
          </div>
        </footer>
      </div>
    </div>
  );
}

export default App;
