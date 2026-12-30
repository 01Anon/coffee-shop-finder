<div align="center">

# ☕ Coffee Shop Finder

**Discover work-friendly cafés tailored to your focus — filtered by Wi-Fi, power outlets, noise level, and seating.**

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.2.1-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![React](https://img.shields.io/badge/React-Vite-61DAFB?style=for-the-badge&logo=react&logoColor=black)
![MariaDB](https://img.shields.io/badge/MariaDB-11.8-003545?style=for-the-badge&logo=mariadb&logoColor=white)
![Firebase](https://img.shields.io/badge/Firebase-Auth-FFCA28?style=for-the-badge&logo=firebase&logoColor=black)
![Google Maps](https://img.shields.io/badge/Google_Maps-API-4285F4?style=for-the-badge&logo=googlemaps&logoColor=white)

![Status](https://img.shields.io/badge/status-in%20development-orange?style=flat-square)
![License](https://img.shields.io/badge/license-MIT-blue?style=flat-square)

</div>

---
## 📖 About the Project

**Coffee Shop Finder** is a full-stack web application designed for students, developers, and remote workers looking for productive spots to work or study. Instead of scrolling through generic restaurant listings, users can discover nearby cafés based on what actually matters for getting work done—**Wi-Fi availability, power outlet access, noise level, and seating capacity**.

The project is built from the ground up with a clean separation between a **React (Vite)** single-page frontend and a **Java 21 / Spring Boot** REST API backed by **MariaDB** via Spring Data JPA / Hibernate. Every milestone—from initial database setup and CORS-verified health checks to JPA schema modeling and geo-search—is structured for scalability, clean Git history, and zero leaked secrets.

### Key Architectural Highlights
* **Decoupled Full-Stack Architecture:** Separate `frontend/` (port `5173`) and `backend/` (port `8080`) modules communicating over REST/JSON with explicit CORS configuration.
* **Relational Data Model:** Four normalized JPA entities (`Cafe`, `User`, `Favorite`, `Review`) auto-managed via Hibernate with enum-backed café attributes (`PowerOutlets`, `NoiseLevel`, `SeatingCapacity`) and unique `(user_id, cafe_id)` constraints on favorites.
* **External Auth Ready:** The `User` entity maps directly to `firebase_uid` so authentication stays offloaded to Firebase Auth while application data remains in MariaDB.
* **Security by Default:** Local credentials (`application.properties`, `.env`, and Firebase service account keys) are strictly excluded via `.gitignore`.
* **Next Up:** Spring Data repositories, Haversine formula–based nearby café discovery, Google Maps integration, and user reviews/favorites endpoints.

## ✨ Features & Roadmap

## Feature Roadmap

| Feature | Status | Details |
| :--- | :--- | :--- |
| Project Setup & Schema | Done | Spring Boot 4 / Java 21, MariaDB, 4 normalized JPA entities (`Cafe`, `User`, `Favorite`, `Review`) |
| Repositories & Haversine Search | Done | Spring Data JPA layer + native SQL Haversine distance query clamped with `LEAST`/`GREATEST` (PR #1) |
| `CafeController` & Data Seeding | Done | `GET /api/cafes`, `GET /api/cafes/{id}`, `GET /api/cafes/nearby`, plus `DataSeeder` with 5 sample cafés (PR #4) |
| Attribute Filters | Done | Optional `hasWifi`, `powerOutlets`, `noiseLevel`, and `seatingCapacity` query filters in `CafeRepository` & `CafeController` |
| React (Vite) Frontend | Planned | Interactive map + café cards connected to the Spring Boot REST API |
| Firebase Auth, Favorites & Reviews | Planned | Token verification, user favorites toggle, and 1–5 star café reviews |

---

## 🏗️ Architecture

```mermaid
flowchart LR
    A[React + Vite SPA<br/>localhost:5173] -->|REST / JSON| B[Spring Boot API<br/>localhost:8080]
    B -->|Spring Data JPA| C[(MariaDB / MySQL<br/>cafefinder)]
    A -.->|Planned| D[Google Maps API]
    A -.->|Planned| E[Firebase Auth]
```

```text
coffee-shop-finder/
├── backend/    # Spring Boot REST API (Maven, Java 21, port 8080)
└── frontend/   # React + Vite SPA (port 5173)
```

---

## 🛠️ Current API Endpoints

## API Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/cafes` | Returns all seeded cafés |
| `GET` | `/api/cafes/{id}` | Returns a single café by ID (`404` if not found) |
| `GET` | `/api/cafes/nearby?lat={lat}&lng={lng}&radiusKm={km}` | Returns cafés within `radiusKm` (default `5.0` km) sorted closest-first via Haversine distance. Supports optional filters: `hasWifi`, `powerOutlets` (`NONE`, `LIMITED`, `PLENTY`), `noiseLevel` (`QUIET`, `MODERATE`, `LOUD`), and `seatingCapacity` (`SMALL`, `MEDIUM`, `LARGE`). |

---

### Sample Tests (Akurdi / Pune)
* **Nearby cafés (no filters — returns 4 Pune-area cafés, excludes Mumbai):**
  ```text
  http://localhost:8080/api/cafes/nearby?lat=18.6505&lng=73.7786&radiusKm=5

---

## 🚀 Getting Started

<details>
<summary><b>Click to expand local setup instructions</b></summary>

### Prerequisites
* **Java 21+** and **Maven** (or use the included `./mvnw` wrapper)
* **Node.js 18+** and **npm**
* **MariaDB** or **MySQL** server

### 1. Database Setup
Start MariaDB/MySQL and create the database with a dedicated user:
```sql
CREATE DATABASE cafefinder;
CREATE USER 'cafeuser'@'localhost' IDENTIFIED BY 'your_strong_password';
GRANT ALL PRIVILEGES ON cafefinder.* TO 'cafeuser'@'localhost';
FLUSH PRIVILEGES;
```

### 2. Backend Setup
Create `backend/src/main/resources/application.properties` *(git-ignored for security)*:
```properties
spring.application.name=coffee-shop-finder-backend
server.port=8080

spring.datasource.url=jdbc:mysql://localhost:3306/cafefinder?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=cafeuser
spring.datasource.password=your_strong_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```
Run the server:
```bash
cd backend
./mvnw spring-boot:run
```

### 3. Frontend Setup
```bash
cd frontend
npm install
npm run dev
```

Visit **`http://localhost:5173`** in your browser — you should see the live backend status from `http://localhost:8080/api/health`.

</details>

---

## 🔐 Security Note
Sensitive configuration files (`backend/src/main/resources/application.properties`, `frontend/.env`, and any `*serviceAccount*.json` keys) are excluded via `.gitignore` and not committed to the repository.

---

<div align="center">

Built by **[Utkarsh Bendale](https://github.com/01Anon)**

</div>
