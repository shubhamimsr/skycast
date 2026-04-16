import React from 'react';
import { motion } from 'framer-motion';
import { useWeather } from '../../context/WeatherContext';

const UnitToggle = () => {
  const { state, dispatch } = useWeather();
  const isCelsius = state.unit === 'C';

  return (
    <div 
      className="unit-toggle-container glass-card"
      onClick={() => dispatch({ type: 'TOGGLE_UNIT' })}
    >
      {/* Sliding Background Indicator */}
      <motion.div
        className="toggle-indicator"
        initial={false}
        animate={{ x: isCelsius ? 0 : 44 }}
        transition={{ type: "spring", stiffness: 500, damping: 30 }}
      />
      
      <div className={`unit-label ${isCelsius ? 'active' : ''}`}>°C</div>
      <div className={`unit-label ${!isCelsius ? 'active' : ''}`}>°F</div>
    </div>
  );
};

export default UnitToggle;