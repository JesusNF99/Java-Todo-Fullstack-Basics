# 🚀 TaskMaster Core: Spring Boot REST & Vanilla UI

A professional implementation of a Task Management System focusing on **Backend Layered Architecture** and **Asynchronous UI communication**. This project demonstrates the core pillars of a Spring Boot application: persistence, business logic decoupling, and centralized error handling.

<p align="center">
  <img src="screenshots/demo.gif" alt="Project Demo" width="700">
  <br>
  <em>Real-time CRUD operations and dynamic error handling.</em>
</p>

---

## Engineering Highlights

* **Layered Architecture (N-Tier):** Strict separation between `Controller`, `Service`, and `Repository` layers to ensure maintainability and testability.
* **Centralized Exception Handling:** Implementation of a `@ControllerAdvice` (GlobalExceptionHandler) to standardize API error responses (e.g., 404 Not Found, 400 Bad Request).
* **Stateless REST API:** Clean endpoints following RESTful standards for resource manipulation.
* **Reactive Vanilla UI:** A high-performance frontend built without heavy frameworks, using **ES6 Fetch API** and **Async/Await** patterns.
* **Modern Styling:** Responsive Dark Mode interface utilizing **CSS Custom Properties** (Variables).

---

## Tech Stack

* **Runtime:** Java 25 & Spring Boot 4.0.3
* **Data:** Spring Data JPA + H2 In-Memory Database.
* **Validation:** Jakarta Bean Validation for data integrity.
* **Utilities:** Project Lombok (Boilerplate reduction).
* **Frontend:** HTML5, CSS3 (Modern Flexbox), JavaScript ES6+.

---

## API Design

| Method | Endpoint | Functionality |
| :--- | :--- | :--- |
| **GET** | `/tasks` | Retrieve all tasks from persistence. |
| **POST** | `/tasks` | Validate and create a new task. |
| **PUT** | `/tasks/{id}` | Update existing task details via ID. |
| **DELETE** | `/tasks/{id}` | Permanent removal of a task resource. |

---

## Quick Start

### Launch Application
1. **Clone & Install:**
   ```bash
   git clone [https://github.com/YOUR_USER/Spring-Boot-Core-Fundamentals.git](https://github.com/YOUR_USER/Spring-Boot-Core-Fundamentals.git)
   ```
2. **Run the backend**
   ```bash
   mvn spring-boot:run
   ```
Access Interface
* Dashboard: The UI is automatically served at http://localhost:8080/index.html

* API Testing: You can use the H2 Console at http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:testdb).
