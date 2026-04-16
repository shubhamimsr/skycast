import React, { useEffect, useState } from "react";
import Particles, { initParticlesEngine } from "@tsparticles/react";
import { loadSlim } from "@tsparticles/slim"; // slim is lighter and faster
import { motion, AnimatePresence } from 'framer-motion';

const WeatherBackground = ({ condition }) => {
  const [init, setInit] = useState(false);

  // This should only run once per app lifecycle
  useEffect(() => {
    initParticlesEngine(async (engine) => {
      await loadSlim(engine);
    }).then(() => {
      setInit(true);
    });
  }, []);

  const configs = {
    Rain: {
      background: { color: "#1a1a2e" },
      particles: {
        number: { value: 160 },
        move: { enable: true, speed: 15, direction: "bottom", straight: true },
        shape: { type: "line" },
        size: { value: { min: 1, max: 3 } },
        opacity: { value: 0.4 }
      }
    },
    Snow: {
      background: { color: "#e2e8f0" },
      particles: {
        number: { value: 100 },
        move: { enable: true, speed: 2, direction: "bottom" },
        shape: { type: "circle" },
        size: { value: { min: 2, max: 5 } },
        opacity: { value: 0.8 }
      }
    },
    Clouds: {
      background: { color: "#4facfe" },
      particles: {
        number: { value: 10 },
        move: { enable: true, speed: 1, direction: "right" },
        shape: { type: "circle" },
        size: { value: { min: 40, max: 80 } },
        opacity: { value: 0.2 }
      }
    },
    Default: {
      background: { color: "#0f172a" },
      particles: {
        number: { value: 30 },
        move: { enable: true, speed: 1 },
        opacity: { value: 0.2 }
      }
    }
  };

  if (!init) return null;

  return (
    <div className="weather-bg-container">
      <AnimatePresence mode="wait">
        <motion.div
          key={condition}
          initial={{ opacity: 0 }}
          animate={{ opacity: 1 }}
          exit={{ opacity: 0 }}
          transition={{ duration: 1 }}
        >
          <Particles 
            id="tsparticles" 
            options={configs[condition] || configs.Default} 
          />
        </motion.div>
      </AnimatePresence>
    </div>
  );
};

export default WeatherBackground;