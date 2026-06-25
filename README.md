# Online Quiz Application

## Overview

The Online Quiz Application is a desktop-based application developed using Java Swing and SQLite. It provides an interactive platform where users can register, log in, attempt quizzes, view history, compete on leaderboards, and receive certificates. Administrators can manage quizzes, add questions, and monitor user performance through analytics.

---

## Technologies Used

* Java
* Java Swing
* JDBC
* SQLite
* iText PDF
* Eclipse IDE

---

## Features

### User Module

* User Registration
* Secure Login
* Search Quiz
* Start Quiz
* Timer Support
* Immediate Answer Feedback
* Quiz History
* Leaderboard
* Certificate Generation
* Logout

### Admin Module

* Admin Login
* Create Quiz
* Add Questions
* View Questions
* View Quizzes
* Analytics Dashboard
* Logout

---

## Project Architecture

UI Layer

↓

Service Layer

↓

DAO Layer

↓

SQLite Database

---

## Database Tables

### users

* user_id
* username
* email
* password_hash
* salt
* role

### quizzes

* quiz_id
* title
* topic
* difficulty

### questions

* question_id
* quiz_id
* question_text
* option_a
* option_b
* option_c
* option_d
* correct_answer

### attempts

* attempt_id
* user_id
* quiz_id
* score
* total_questions
* percentage
* attempt_date

---

## Security Features

* Password Hashing with Salt
* Duplicate Username Validation
* Role-Based Access Control
* Secure Authentication

---

## Screenshots

* Login Page
* User Dashboard
* Quiz Screen
* History Page
* Leaderboard
* Admin Dashboard
* Analytics Dashboard
* Certificate Generation

---

## Future Enhancements

* Spring Boot REST API
* Email Verification
* OTP Authentication
* Dark Mode
* Cloud Deployment
* Mobile Application Support

---

## Conclusion

The Online Quiz Application provides a secure and interactive environment for conducting quizzes. The project demonstrates practical implementation of Java Swing, JDBC, SQLite, Object-Oriented Programming, and layered architecture.

## Author

Sk Munvar ali
