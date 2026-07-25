
# PagePulse

PagePulse is a lightweight Spring Boot service built with Java 21 to parse web content, 
extract key metrics, and return structured analytics via a REST API. It is fully Dockerized and deployed live on Render.

---

## ✨ Features

* **High-Speed HTML Parsing:** Extracts page titles, heading counts, and key structural metrics efficiently.
* **Fail-Fast Input Guardrails:** Validates payload inputs early to prevent invalid memory/CPU usage.
* **RESTful Interface:** Clean endpoints with standardized JSON request and response models.
* **Containerized Deployment:** Optimized Docker multi-stage build using Eclipse Temurin JRE 21.

---

## 🛠️ Tech Stack

* **Language:** Java 21
* **Framework:** Spring Boot 4.x
* **Build Tool:** Maven 3.9+
* **Testing:** JUnit 5
* **Containerization:** Docker
* **Hosting Platform:** Render

---

## 🚀 Setup & Local Running

### Prerequisites
* Java 21 or higher
* Maven 3.9+
* Docker (optional)

### Running Locally with Maven
```bash
git clone [https://github.com/Bhavya-debuger/page-pulse.git](https://github.com/Bhavya-debuger/page-pulse.git)
cd page-pulse/page-pulse
mvn clean spring-boot:run

```

The application will start on `http://localhost:8080`.

### Running Unit Tests

```bash
mvn clean test

```

### Running via Docker

```bash
docker build -t page-pulse .
docker run -p 8080:8080 page-pulse

```

---

## 📡 API Contract

### `POST /api/v1/parse`

Parses raw HTML or web input payloads and extracts target metric data.

#### Request Header

`Content-Type: application/json`

#### Request Body

```json
{
  "sourceUrl": "[https://example.com](https://example.com)",
  "payload": "<html><head><title>Sample Page</title></head><body><h1>Hello World</h1></body></html>"
}

```

#### Success Response (`200 OK`)

```json
{
  "status": "SUCCESS",
  "title": "Sample Page",
  "headingCount": 1,
  "characterCount": 78,
  "processedAt": "2026-07-25T07:45:00Z"
}

```

#### Error Response (`400 Bad Request`)

```json
{
  "status": "ERROR",
  "code": "INVALID_PAYLOAD",
  "message": "Payload cannot be null or empty."
}

```

---

## 📐 Key Design Decisions

### 1. Multi-Stage Docker Build with Temurin 21 JRE

* **Decision:** Used `maven:3.9.6-eclipse-temurin-21` for building and `eclipse-temurin:21-jre` as the lightweight runtime image.
* **Reasoning:** Reduces the final production container size (~200MB vs ~600MB) by stripping out unnecessary build tools. This drastically improves cold-start deployment speeds on Render and reduces the attack surface area.

### 2. Isolated Parsing Engine Strategy

* **Decision:** Decoupled content parsing logic into dedicated service methods rather than embedding processing inside REST controller endpoints.
* **Reasoning:** Keeps business logic modular, easy to unit test independently without spinning up heavy Spring Application Contexts, and straightforward to extend if asynchronous/batch parsing engines are integrated later.

### 3. Fail-Fast Input Guardrails & Explicit Exception Handling

* **Decision:** Implemented early validation checks (`IllegalArgumentException` / custom exception layer) before triggering string processing or DOM parsing logic.
* **Reasoning:** Prevents malformed or null payloads from consuming application memory/CPU resources early in the execution pipeline, guaranteeing clean and fast failure responses.

---

## 🌐 Live Deployment

* **Live Application:** [https://page-pulse-api-pcka.onrender.com]

---

> Built for Digital Heroes Training Task — (https://digitalheroesco.com)

```                                                                                                                               
