# CoderHack Leaderboard API

A Spring Boot RESTful API to manage the leaderboard of a coding contest.  
The application allows user registration, score updates, badge assignment, and leaderboard retrieval using MongoDB for persistence.

---

## 🛠 Tech Stack

- Java 17
- Spring Boot
- Spring Data MongoDB
- MongoDB
- Maven
- JUnit 5
- Mockito
- Postman

---

## 📌 Features

- Register users for a coding contest
- Update user scores
- Automatically assign badges based on score
- Retrieve leaderboard sorted by score
- Delete users
- Validation and global error handling
- Unit tests for service and controller layers

---

## 🏅 Badge Rules

| Score Range | Badge |
|------------|-------|
| 1 – 29 | Code Ninja |
| 30 – 59 | Code Champ |
| 60 – 100 | Code Master |

- A user can have **maximum 3 unique badges**
- Duplicate badges are not allowed

---

## 📂 Project Structure

src
├── main
│ ├── java/com/coderhack/leaderboard
│ │ ├── controller
│ │ ├── service
│ │ ├── repository
│ │ ├── model
│ │ ├── dto
│ │ ├── exception
│ │ └── util
│ └── resources
│ └── application.yml
└── test
└── java/com/coderhack/leaderboard
├── controller
└── service

## 🚀 API Endpoints

| Method | Endpoint | Description |
|------|---------|-------------|
| POST | `/users` | Register a new user |
| GET | `/users` | Get all users (sorted by score) |
| GET | `/users/{userId}` | Get user by ID |
| PUT | `/users/{userId}?score={value}` | Update user score |
| DELETE | `/users/{userId}` | Delete user |

---

## 📥 Sample Request

### Register User
```json
{
  "userId": "1",
  "username": "udhyam"
}