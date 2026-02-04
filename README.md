📌 Project Description

This is a simple Spring Boot application that demonstrates pagination using Spring Data JPA.
It uses an H2 in-memory database and exposes REST APIs to fetch student data page by page.

🚀 Technologies Used

Java

Spring Boot

Spring Data JPA

H2 Database

Maven

🎯 Project Purpose

To understand pagination in Spring Boot

To learn how Spring Data JPA handles large datasets efficiently

To practice REST API development

📂 Features

Add sample student data on application startup

Fetch students with pagination

In-memory H2 database support

▶️ How to Run the Project

Clone the repository

Open the project in Spring Tool Suite / Eclipse / IntelliJ

Run the main class:

PaginationApplication.java


Application will start on:

http://localhost:8081

🌐 API Example
GET /students?page=0&size=5

🗄️ H2 Database Console

URL: http://localhost:8081/h2-console

JDBC URL: jdbc:h2:mem:testdb

Username: sa

Password: (leave empty)


