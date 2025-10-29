# Flipkart-Ready: E-commerce Product & Order API

This project is a backend API built specifically to match the requirements of the Application Engineer role at Flipkart. It's a simple, high-performance e-commerce service developed in one day.

It demonstrates proficiency in all the required technologies from the job description: **Java**, **MongoDB**, **REST APIs**, and core **OOP principles**.

## 🚀 Core Features

* **Product API:** Add new products to the inventory (`POST /api/products`).
* **Product API:** Get a list of all available products (`GET /api/products`).
* **Order API:** Create a new order with customer details (`POST /api/orders`).
* **Order API:** Get a list of all placed orders (`GET /api/orders`).

## 🛠️ Technology Stack

* **Language:** **Java** (JDK 17)
* **Framework:** Spring Boot (for fast, modern REST APIs)
* **Database:** **MongoDB** (NoSQL database, as requested)
* **APIs:** **REST APIs** with **JSON**
* **Build Tool:** Maven
* **Testing:** Postman

## Running the Project

1.  **Start MongoDB:** Ensure a MongoDB server is running on `mongodb://localhost:27017`.
2.  **Run the App:** Run the `FlipkartApiApplication.java` file.
3.  **Test:** Use Postman to send requests to the endpoints (e.g., `POST http://localhost:8080/api/products`).