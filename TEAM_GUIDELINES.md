# Team Guidelines – Student Management System

## 1. Project Overview

This project is a Java desktop-based Student Management System developed collaboratively by six team members as part of the Advanced Programming course.

**Technologies:**
- Java 25
- Java Swing
- MySQL
- JDBC
- Maven
- Git and GitHub
- JUnit

## 2. Team Responsibilities

| Member | Responsibility | Git Branch |
|---|---|---|
| Member 1 () | Database configuration, integration and testing | `feature/database` |
| Member 2 | Authentication and user management | `feature/authentication` |
| Member 3 | Student management | `feature/students` |
| Member 4 | Instructor management | `feature/instructors` |
| Member 5 | Course management and registration | `feature/courses` |
| Member 6 | Grade management and academic results | `feature/grades` |

## 3. Project Architecture

```text
src/
├── main/
│   ├── java/
│   │   └── com/studentmanagement/
│   │       ├── config/
│   │       ├── model/
│   │       ├── dao/
│   │       ├── service/
│   │       ├── ui/
│   │       └── util/
│   └── resources/
│       └── images/
└── test/
    └── java/
        └── com/studentmanagement/
```

### Package Responsibilities

- `config`: Database connection and application configuration.
- `model`: Application entity classes.
- `dao`: Database operations using JDBC.
- `service`: Business logic and validation.
- `ui`: Java Swing screens.
- `util`: Reusable helper classes.

## 4. Git and GitHub Collaboration

- `main` is the stable integration branch.
- Each member works on their assigned feature branch.
- Never commit unfinished work directly to `main`.
- Do not force-push to shared branches.
- Pull the latest changes before starting new work.
- Push completed work and create a Pull Request.
- Review changes before merging into `main`.

### Commit Message Examples

```text
Add database connection configuration
Implement user authentication
Add student CRUD operations
Create instructor management interface
Implement course registration
Add grade management functionality
```

## 5. Java Coding Standards

- Use PascalCase for class names.
- Use camelCase for methods and variables.
- Use uppercase letters with underscores for constants.
- Use meaningful names.
- Keep methods focused on one responsibility.
- Apply OOP principles appropriately.
- Handle exceptions properly.
- Avoid unnecessary duplicate code.

## 6. Database Guidelines

- Use MySQL.
- Use JDBC for database connectivity.
- Define primary keys and foreign keys appropriately.
- Use prepared statements to prevent SQL injection.
- Validate data before database operations.
- Use transactions where necessary.
- Never store plain-text passwords.

## 7. Interface Development Guidelines

- Use Java Swing.
- Maintain a consistent interface design.
- Provide validation and error messages.
- Confirm important operations such as deletion.
- Keep database logic separate from UI components.

## 8. Testing and Quality Assurance

Each team member must:
- Test their assigned functionality.
- Check valid and invalid inputs.
- Handle exceptions.
- Test database operations.
- Fix errors before creating a Pull Request.

## 9. Team Communication

- Communicate development progress regularly.
- Discuss shared architecture changes.
- Report problems early.
- Coordinate before modifying another member's module.

## 10. Important Rules

1. Follow the agreed project architecture.
2. Do not delete shared files without discussion.
3. Never commit passwords or database credentials.
4. Do not commit the Maven `target/` directory.
5. Test changes before pushing.
6. Keep the `main` branch stable.
7. Document important implementation decisions.

---

**Student Management System Development Team**

*Develop. Collaborate. Test. Improve.*