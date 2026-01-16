
# Machine Events Backend Service

This project is a **Spring Boot backend application** built as part of the **Backend Developer Internship technical assessment**.  
It ingests machine events and provides aggregated statistics over a given time range.

---

## 🚀 Tech Stack

- Java 17+
- Spring Boot 4.x
- Spring Web
- Spring Data JPA
- H2 In-Memory Database
- Maven
- Postman (for API testing)

---

## 📂 Project Structure

```
machine-events
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com.solvei8.machineevents
│   │   │       ├── controller
│   │   │       ├── model
│   │   │       ├── repository
│   │   │       ├── service
│   │   │       └── MachineEventsApplication.java
│   │   └── resources
│   │       └── application.yml
│   └── test
├── pom.xml
└── README.md
```

---

## ⚙️ How to Run the Application

### Prerequisites
- Java 17 or higher
- Maven installed and added to PATH

### Steps
```bash
mvn clean
mvn spring-boot:run
```

The application will start on:
```
http://localhost:8080
```

---

## 🧪 API Endpoints

### 1️⃣ Ingest Machine Event

**POST** `/events`

**Headers**
```
Content-Type: application/json
```

**Request Body**
```json
{
  "eventId": "evt-101",
  "eventTime": "2026-01-16T10:30:00Z",
  "machineId": "machine-1",
  "durationMs": 2500,
  "defectCount": 1
}
```

**Response**
```
201 Created
```

---

### 2️⃣ Get Machine Statistics

**GET** `/events/stats`

**Query Parameters**
- `machineId` (String)
- `start` (ISO-8601 datetime)
- `end` (ISO-8601 datetime)

**Example**
```
GET /events/stats?machineId=machine-1&start=2026-01-16T00:00:00Z&end=2026-01-17T00:00:00Z
```

**Response**
```json
{
  "machineId": "machine-1",
  "totalEvents": 1,
  "totalDurationMs": 2500,
  "totalDefects": 1
}
```

If no events exist for the given machine or time range, the API returns zero values with `200 OK`.

---

## 🗄 Database

- Uses **H2 in-memory database**
- Resets automatically on application restart
- No external DB setup required

---

## 🧠 Design Notes

- RESTful API design
- Input validation using `jakarta.validation`
- Clean separation of Controller, Service, Repository layers
- Graceful handling of empty datasets

---

## 🧑‍💻 Author

**Sharanu Mahagonkar**  
Backend Developer Internship Candidate

---

## ✅ Status

✔ Assignment completed  
✔ All endpoints tested via Postman  
✔ Ready for review
