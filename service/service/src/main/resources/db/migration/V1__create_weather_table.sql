CREATE TABLE IF NOT EXISTS weather_data (
    id                  BIGSERIAL PRIMARY KEY,
    city                VARCHAR(100)     NOT NULL,
    country_code        VARCHAR(10),
    temperature         DOUBLE PRECISION NOT NULL,
    feels_like          DOUBLE PRECISION,
    temp_min            DOUBLE PRECISION,
    temp_max            DOUBLE PRECISION,
    humidity            INTEGER,
    pressure            INTEGER,
    wind_speed          DOUBLE PRECISION,
    wind_direction      INTEGER,
    weather_main        VARCHAR(50),
    weather_description VARCHAR(150),
    weather_icon        VARCHAR(20),
    visibility          INTEGER,
    cloudiness          INTEGER,
    sunrise             TIMESTAMP,
    sunset              TIMESTAMP,
    fetched_at          TIMESTAMP NOT NULL DEFAULT NOW(),
    created_at          TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_weather_city         ON weather_data (city);
CREATE INDEX idx_weather_fetched_at   ON weather_data (fetched_at DESC);
CREATE INDEX idx_weather_city_fetched ON weather_data (city, fetched_at DESC);