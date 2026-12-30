# Student Management System

A Java-based desktop application designed to simplify and organize student academic and administrative activities.

## 1. Project Overview

The **Student Management System (SMS)** is a desktop application developed using Java Swing, MySQL, and JDBC.

The system aims to provide an organized platform for managing student information, instructors, courses, course registrations, and academic grades.

This project is developed as part of an Advanced Programming course.

## 2. Project Objectives

- Automate student information management.
- Simplify academic and administrative activities.
- Provide secure user authentication and role-based access.
- Manage courses, instructors, and student registrations.
- Improve the accuracy and accessibility of academic records.

## 3. Planned Features

### Administrator
- Secure login.
- Manage student and instructor accounts.
- Manage courses and instructor assignments.
- Review and approve submitted grades.
- View academic reports.

### Student
- User registration and login.
- Manage personal profile.
- View available courses.
- Register for courses.
- View approved grades and academic results.

### Instructor
- Secure login.
- View assigned courses.
- View registered students.
- Enter and update student grades.
- Submit grades for administrator approval.

### General Features
- Search and sort records.
- Create, read, update, and delete operations (CRUD).
- Input validation and error handling.
- Confirmation messages for important operations.
- Profile image upload and display.
- Secure password handling.

## 4. Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| Java Swing | Desktop graphical interface |
| MySQL | Database management |
| JDBC | Database connectivity |
| Maven | Dependency management and build |
| Git | Version control |
| GitHub | Team collaboration |
| JUnit | Unit testing |

## 5. Project Structure

```text
Student-Management-systems-java-/
│
├── pom.xml
├── README.md
├── .gitignore
│
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/studentmanagement/
    │   │       ├── config/
    │   │       ├── model/
    │   │       ├── dao/
    │   │       ├── service/
    │   │       ├── ui/
    │   │       └── util/
    │   │
    │   └── resources/
    │       └── images/
    │
    └── test/
        └── java/
            └── com/studentmanagement/
```

## 6. Requirements

To build and run this project, you need:

- Java Development Kit (JDK).
- Apache Maven.
- MySQL Server.
- Git.

## 7. Installation and Setup

### Step 1: Clone the repository

```bash
git clone https://github.com/firoyyeab-maker/Student-Management-systems-java-.git
```

### Step 2: Enter the project directory

```bash
cd Student-Management-systems-java-
```

### Step 3: Build the project

```bash
mvn clean compile
```

### Step 4: Database Configuration

Database creation, table definitions, and JDBC configuration instructions will be provided as development progresses.

## 8. Team Collaboration

The project is developed collaboratively by a team of six members using Git and GitHub.

Development branches:

- `feature/database`
- `feature/authentication`
- `feature/students`
- `feature/instructors`
- `feature/courses`
- `feature/grades`

### Contribution Workflow

1. Clone the project repository.
2. Switch to your assigned feature branch.
3. Implement and test your assigned module.
4. Commit your changes with a meaningful commit message.
5. Push your branch to GitHub.
6. Create a Pull Request for review and integration.

All contributions should follow the agreed project structure and coding conventions.

## 9. Development Status

**Status:** Initial project setup completed. Application development is in progress.

## 10. Repository

GitHub: https://github.com/firoyyeab-maker/Student-Management-systems-java-

---

**Student Management System**

Developed as a collaborative Advanced Programming course project.
