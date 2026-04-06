# Finance Data Processing and Access Control Backend

## 🚀 Overview
This project is a backend system for managing financial records with role-based access control and dashboard analytics.

It demonstrates API design, data modeling, business logic implementation, and access control mechanisms.

---

## 🛠 Tech Stack
- Java
- Spring Boot
- Spring Data JPA
- H2 / MySQL
- Lombok

---

## 📌 Features

### 👤 User Management
- Create and manage users
- Assign roles (ADMIN, ANALYST, VIEWER)
- Active/inactive status

### 💰 Financial Records
- Create, update, delete records
- Fields: amount, type, category, date, notes
- Filtering by type, category, date

### 📊 Dashboard APIs
- Total income
- Total expense
- Net balance
- Category-wise totals

### 🔐 Role-Based Access Control
- ADMIN → full access
- ANALYST → read + dashboard
- VIEWER → read-only

### ⚠️ Validation & Error Handling
- Input validation using annotations
- Global exception handling

---

## 📡 API Endpoints

### Users
- POST /users
- GET /users

### Records
- POST /records
- GET /records
- PUT /records/{id}
- DELETE /records/{id}
- GET /records/filter

### Dashboard
- GET /dashboard/summary

---

## ▶️ How to Run

1. Clone the repo
2. Open in IntelliJ
3. Run the application
4. Use Postman to test APIs

---

## ⚙️ Assumptions
- Authentication is simplified
- Role is passed via request header
- No production-level security implemented

---

## ⚖️ Trade-offs
- Chose simplicity over full authentication (JWT)
- Focused on clean structure and logic
- Used in-memory DB for faster setup

---

## ✨ Future Improvements
- JWT Authentication
- Pagination
- Advanced analytics
- Unit testing

---