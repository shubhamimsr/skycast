// src/components/weather/WeatherCard.jsx

import React from 'react';
import { useWeather } from '../../context/WeatherContext';
import { Wind, Droplets, Gauge, Eye } from 'lucide-react';
import { motion } from 'framer-motion';

const WeatherCard = ({ data }) => {
  const { state } = useWeather();
  const displayTemp = (c) => state.unit === 'C' ? Math.round(c) : Math.round((c * 9/5) + 32);

  return (
    <motion.div initial={{ y: 20, opacity: 0 }} animate={{ y: 0, opacity: 1 }}>
      {/* Main Feature Card */}
      <div className="glass-card p-5 text-center mb-4">
        {/* City Name - forced white and high tracking */}
        <h5 className="text-white opacity-75 text-uppercase mb-2" style={{ letterSpacing: '3px' }}>
          {data.city}, {data.countryCode}
        </h5>
        
        <div className="d-flex justify-content-center align-items-center my-4">
          <img src={data.weatherIconUrl} alt="icon" className="float-anim" style={{ width: 140, filter: 'drop-shadow(0 0 20px rgba(255,255,255,0.2))' }} />
          <h1 className="temp-display ms-3">{displayTemp(data.temperature)}°</h1>
        </div>

        {/* Weather Description - forced bright white */}
        <h2 className="text-white fw-light display-6 text-capitalize">
          {data.weatherDescription}
        </h2>
      </div>

      {/* Stats Grid */}
      <div className="row g-4">
        {[
          { icon: <Droplets size={24} color="#60a5fa"/>, label: "Humidity", val: `${data.humidity}%` },
          { icon: <Wind size={24} color="#94a3b8"/>, label: "Wind Speed", val: `${data.windSpeed} m/s` },
          { icon: <Gauge size={24} color="#fbbf24"/>, label: "Pressure", val: `${data.pressure} hPa` },
          { icon: <Eye size={24} color="#34d399"/>, label: "Visibility", val: `${data.visibility / 1000} km` }
        ].map((stat, i) => (
          <div key={i} className="col-6 col-md-3">
            <div className="glass-card p-4 text-center h-100">
              <div className="mb-3">{stat.icon}</div>
              <p className="stat-label mb-1">{stat.label}</p>
              <h4 className="stat-value mb-0">{stat.val}</h4>
            </div>
          </div>
        ))}
      </div>
    </motion.div>
  );
};

export default WeatherCard;