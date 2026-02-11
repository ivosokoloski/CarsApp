# Cars App

**Cars App** is a **Spring Boot mini application** intended for practicing and strengthening the fundamental and beginner concepts of Spring Boot, with a special focus on the **MVC architecture**.

## 📌 Description

The application represents a simple **demo platform for adding cars and advertising them for sale**.  
The purpose of the project is not commercial use, but **learning through practical implementation** of key Spring Boot technologies and concepts.

The project is developed as an exercise for:
- understanding the MVC model
- working with a database
- implementing security
- basics of authentication and authorization
- integration of e-mail verification

## 🧱 Architecture

The application is built according to the **MVC (Model–View–Controller)** architectural pattern:

- **Model** – entities and business logic
- **View** – presentation of data (HTML/Thymeleaf)
- **Controller** – handling HTTP requests and communication between the model and the view

This approach enables clear separation of responsibilities and better code organization.

## ⚙️ Functionalities

- Adding cars
- Displaying car sale listings
- User registration and login
- E-mail address verification by sending e-mail messages
- Access control to functionalities based on roles

## 🔐 Security (Spring Security)

The application integrates **Spring Security**, through which the following are implemented:

- **Authentication**
  - User login
  - Verification of user credentials

- **Authorization**
  - Restricting access to certain functionalities
  - Different access levels (e.g. only logged-in users can add listings)
  - Protection of endpoints based on role or user status

This approach enables a basic, but realistic security configuration as in real Spring applications.

## 🗄 Database

- **PostgreSQL**
- Persistence of users and listings
- Connection via **Spring Data JPA**

## 🛠 Technologies Used

- Java
- Spring Boot
- Spring MVC
- Spring Security
- Spring Data JPA
- PostgreSQL
- Thymeleaf
- JavaMail / Email Service

## 🎯 Project Goal

The goal of this project is:
- Practicing the **MVC concept**
- Gaining fundamental knowledge of **Spring Boot**
- Practical implementation of **authentication and authorization**
- Working with a database in a real application
- Preparation for more complex Spring Boot projects

---

📌 *The project is an educational demo application intended for learning and practicing the fundamental concepts of Spring Boot and the MVC architecture.*
