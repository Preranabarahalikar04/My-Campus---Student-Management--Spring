# My Campus - Student Management System

A console-based Student Management System developed as part of **Assignment 2** using the **Spring Framework without Spring Boot**.

This project demonstrates core Spring concepts such as **IoC (Inversion of Control)** and **Dependency Injection**, along with a clean layered architecture. Student data is stored in memory using an **ArrayList**, so no database is required.

## Technologies Used

- **Java 11** - Programming language
- **Maven** - Build and dependency management tool
- **Spring Framework 5.3.39** - Spring Context for IoC and Dependency Injection
- **ArrayList** - In-memory data storage

## Spring Concepts Implemented

- **IoC (Inversion of Control):** Spring container creates and manages objects instead of manually using the `new` keyword for service and repository classes.
- **Dependency Injection:** `StudentRepository` is injected into `StudentService` using **Constructor Injection**.
- **Annotation-Based Configuration:** `@Configuration` and `@ComponentScan` are used in `AppConfig` to configure Spring without XML.
- **Stereotype Annotations:** `@Service` for the service layer and `@Repository` for the data layer.
- **Application Context:** `AnnotationConfigApplicationContext` is used to start the Spring container.

## Features

1. **Add Student** - Add a new student with ID, name, email, and course. Duplicate IDs are not allowed.
2. **View All Students** - Display all students stored in the ArrayList.
3. **Update Student** - Update name, email, and course of an existing student by ID.
4. **Delete Student** - Delete a student record by ID.
5. **Search Student** - Search students by name.

## Project Structure
```

src/main/java/com/training/
├── Main.java
├── config/
│   └── AppConfig.java
├── model/
│   └── Student.java
├── repository/
│   ├── StudentRepository.java
│   └── InMemoryStudentRepository.java
└── service/
    └── StudentService.java
```
- **model** - Contains the `Student` class with fields, constructors, getters, and setters.
- **repository** - Handles data storage and operations using an in-memory `ArrayList`.
- **service** - Contains business logic and validation, such as checking duplicate IDs and student existence.
- **config** - Contains Spring configuration for component scanning.
- **Main** - Provides the console menu and takes user input using `Scanner`.

## How to Run

Make sure Java and Maven are installed, then run:
```
mvn compile exec:java
```
## Sample Menu
--- My Campus - Student Management System ---
1. Add Student
2. View All Students
3. Update Student
4. Delete Student
5. Search Student by Name
6. Exit
Enter choice:
```
--- My Campus - Student Management System ---
1. Add Student
2. View All Students
3. Update Student
4. Delete Student
5. Search Student by Name
6. Exit
Enter choice:
```

## Future Improvements

- Build a REST API using Spring Boot
- Connect with a database using Spring Data JPA
- Add a web-based frontend
- Implement automated unit tests
- Add authentication and authorization
