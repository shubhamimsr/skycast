# SkyCast 🌤️
### Real-time Atmospheric Insights

A Full Stack weather application that integrates the **OpenWeatherMap API** to deliver live weather data with a dynamic, theme-switching UI. The system fetches, stores, and serves weather information through a clean REST API — built as a demonstration of real-world third-party API integration.

---

## ✨ Features

- 🌡️ **Live weather data** fetched directly from OpenWeatherMap
- 🔄 **°C / °F toggle** — instant temperature unit conversion
- 🎨 **Dynamic UI themes** — background adapts based on weather conditions (day/night, clouds, clear sky, etc.)
- 🏙️ **City search** — fetch and display weather for any city worldwide
- 🗄️ **Weather history** — all fetched data is persisted in PostgreSQL
- 📅 **Date-range queries** — retrieve historical weather between two timestamps
- ⚖️ **City comparison** — compare live weather between two cities side by side
- 📋 **Tracked cities** — list all cities whose data has been stored
- 📖 **Swagger UI** — fully documented and explorable REST API

---

## 📸 Glimpse

<p align="center">
  <img src="https://github.com/user-attachments/assets/e263d309-a885-44b2-8d76-4070c9a7c7e5" alt="SkyCast Light Theme" width="48%" style="border-radius: 10px;" />
  &nbsp;
  <img src="https://github.com/user-attachments/assets/aad4aa98-1352-4b72-958b-ab7194444ba5" alt="SkyCast Dark Theme" width="48%" style="border-radius: 10px;" />
</p>

<p align="center">
  <img src="https://github.com/user-attachments/assets/a0517d69-7990-4c99-8981-9f96b2097f0e" alt="SkyCast Dark Theme Night" width="48%" style="border-radius: 10px;" />
</p>

---

## 🛠️ Tech Stack

| Layer       | Technology                              |
|-------------|------------------------------------------|
| Language    | Java 17                                  |
| Backend     | Spring Boot 3.2                          |
| API Client  | Spring WebFlux (`WebClient`)             |
| Database    | PostgreSQL + Spring Data JPA             |
| Migrations  | Flyway                                   |
| Validation  | Spring Boot Validation                   |
| API Docs    | SpringDoc OpenAPI (Swagger UI) 2.3.0     |
| Frontend    | ReactJS                                  |
| Third-Party | OpenWeatherMap REST API                  |

---

## 🔌 REST API Endpoints

Base path: `/api/v1/weather`

| Method | Endpoint          | Description                                      |
|--------|-------------------|--------------------------------------------------|
| POST   | `/fetch`          | Fetch live weather for a city and persist it     |
| GET    | `/latest`         | Get the most recently stored weather for a city  |
| GET    | `/history`        | Get full stored weather history for a city       |
| GET    | `/history/range`  | Get weather history between two timestamps       |
| GET    | `/compare`        | Compare latest weather between two cities        |
| GET    | `/cities`         | List all cities currently being tracked          |
| GET    | `/health`         | Service health check                             |

### Example Requests

```bash
# Fetch and store weather for a city
POST /api/v1/weather/fetch?city=Pune

# Get latest weather
GET /api/v1/weather/latest?city=Pune

# Get history in a date range
GET /api/v1/weather/history/range?city=Pune&from=2024-01-01T00:00:00&to=2024-12-31T23:59:59

# Compare two cities
GET /api/v1/weather/compare?city1=Pune&city2=Hyderabad
```

---

## ⚙️ Configuration

### Backend — `application.yml`

```yaml
server:
  port: 8080

spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/weatherdb
    username: your_db_username
    password: your_db_password
  jpa:
    hibernate:
      ddl-auto: validate
    show-sql: true
  flyway:
    enabled: true
    locations: classpath:db/migration

openweather:
  api:
    key: your_openweathermap_api_key
    base-url: https://api.openweathermap.org/data/2.5

springdoc:
  swagger-ui:
    path: /swagger-ui.html
```

### Frontend — `.env`

```env
REACT_APP_API_BASE_URL=http://localhost:8080/api/v1/weather
```

> ⚠️ Never commit your `application.yml` with real credentials or the `.env` file to version control. Use environment variables or a secrets manager in production.

---

## 🚀 Running the Application

### Prerequisites

- Java 17
- Maven 3.8+
- Node.js 18+ & npm
- PostgreSQL running locally
- An OpenWeatherMap API key → [Get one free](https://home.openweathermap.org/users/sign_up)

### 1. Create the Database

```sql
CREATE DATABASE weatherdb;
```

### 2. Start the Backend

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

Backend runs at: `http://localhost:8080`

### 3. Start the Frontend

```bash
cd frontend
npm install
npm start
```

Frontend runs at: `http://localhost:3000`

---

## 📖 Swagger UI

Once the backend is running, explore all endpoints interactively at:

```
http://localhost:8080/swagger-ui/index.html
```

---

## 🔑 Getting an OpenWeatherMap API Key

1. Sign up at [openweathermap.org](https://home.openweathermap.org/users/sign_up)
2. Go to **API Keys** in your account dashboard
3. Copy the default key or generate a new one
4. Paste it into `application.yml` under `openweather.api.key`

> Free tier supports up to **60 calls/minute** — more than enough for development.

---

## 👤 Author

**iMSR** — Weather Systems © 2025
