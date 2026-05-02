# URL Shortener API 🔗

A production-style URL Shortener REST API built with Spring Boot, JPA and MySQL.

## Features
- Shorten any long URL to a 6-character code
- Custom short codes (e.g. `/github`, `/mylink`)
- Redirect via HTTP 302
- Global exception handling

## Tech Stack
- Java 17
- Spring Boot 3.2
- Spring Data JPA + Hibernate
- MySQL
- Lombok
- Bean Validation

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/urls` | Create a short URL |
| GET | `/{shortCode}` | Redirect to original URL |
| GET | `/api/urls/{shortCode}/stats` | Get click stats |
| GET | `/api/urls` | List all URLs |
| DELETE | `/api/urls/{shortCode}` | Delete a short URL |

## How to Run

1. Clone the repo
2. Create MySQL database: `CREATE DATABASE url_shortener_db;`
3. Set environment variable: `DB_PASSWORD=your_password`
4. Run: `mvn spring-boot:run`
5. Test at: `http://localhost:8080`

## Sample Request

POST /api/urls
{
"originalUrl": "https://github.com",
"customCode": "github",
"expiresInHours": 24
}