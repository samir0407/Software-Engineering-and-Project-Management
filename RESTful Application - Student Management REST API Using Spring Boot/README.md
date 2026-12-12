# Student Management REST API Using Spring Boot

A simple RESTful web application developed using **Java Spring Boot** to manage student information through CRUD (Create, Read, Update, Delete) operations.

---

## 1. Project Overview

The Student Management REST API is a backend application that allows users to manage student information using RESTful web services.

The application provides different API endpoints to add new students, view all students, search for a student by ID, update student information, and delete student records.

This project is developed as part of a Spring Boot assignment to understand the fundamentals of REST API development and HTTP methods.

## 2. Project Objectives

The main objectives of this project are:

- To understand the fundamentals of Spring Boot.
- To develop RESTful web services using Spring Web.
- To implement CRUD operations.
- To understand HTTP methods such as GET, POST, PUT, and DELETE.
- To handle JSON request and response data.
- To test REST API endpoints using Postman.
- To understand how a backend application manages student information.

## 3. Technologies Used

The following technologies and tools are used in this project:

| Technology | Purpose |
|---|---|
| Java | Programming Language |
| Spring Boot | Backend Application Framework |
| Spring Web | REST API Development |
| Maven | Dependency Management |
| Postman | API Testing |
| JSON | Data Exchange Format |
| ArrayList | Temporary Data Storage |
| GitHub | Source Code Hosting |

**Note:** A database is not mandatory for this assignment. Student information can be stored temporarily using Java ArrayList.

## 4. Student Information

Each student contains the following information:

| Field | Description | Example |
|---|---|---|
| ID | Unique Student ID | IT24007 |
| Name | Student Name | Samir Tahrian |
| Email | Student Email | samir1002@gmail.com |
| Department | Academic Department | ICT |
| Semester | Current Semester | 5th |

### Sample Student JSON

```json
{
  "id": "IT24007",
  "name": "Samir Tahrian",
  "email": "samir1002@gmail.com",
  "department": "ICT",
  "semester": "5th"
}
```

## 5. Main Features

This application provides five main REST API operations.

### 5.1 Add a Student

- HTTP Method: POST
- Endpoint: `/api/students`
- Description: Adds a new student to the application.

**Sample Request Body:**

```json
{
  "id": "IT24007",
  "name": "Samir Tahrian",
  "email": "samir1002@gmail.com",
  "department": "ICT",
  "semester": "5th"
}
```

**Expected Response:**

```json
{
  "id": "IT24007",
  "name": "Samir Tahrian",
  "email": "samir1002@gmail.com",
  "department": "ICT",
  "semester": "5th"
}
```

### 5.2 View All Students

- HTTP Method: GET
- Endpoint: `/api/students`
- Description: Retrieves the information of all students.

**Expected Response:**

```json
[
  {
    "id": "IT24007",
    "name": "Samir Tahrian",
    "email": "samir1002@gmail.com",
    "department": "ICT",
    "semester": "5th"
  }
]
```

### 5.3 View Student by ID

- HTTP Method: GET
- Endpoint: `/api/students/{id}`
- Example: `/api/students/IT24007`
- Description: Retrieves a specific student's information using the student ID.

**Expected Response:**

```json
{
  "id": "IT24007",
  "name": "Samir Tahrian",
  "email": "samir1002@gmail.com",
  "department": "ICT",
  "semester": "5th"
}
```

### 5.4 Update Student

- HTTP Method: PUT
- Endpoint: `/api/students/{id}`
- Example: `/api/students/IT24007`
- Description: Updates the information of an existing student.

**Sample Request Body:**

```json
{
  "id": "IT24007",
  "name": "Samir Tahrian",
  "email": "samir1002@gmail.com",
  "department": "ICT",
  "semester": "6th"
}
```

**Expected Response:** The updated student information.

### 5.5 Delete Student

- HTTP Method: DELETE
- Endpoint: `/api/students/{id}`
- Example: `/api/students/IT24007`
- Description: Deletes a student using the specified student ID.

**Expected Response:** A successful deletion message.

## 6. API Endpoint Summary

| HTTP Method | Endpoint | Operation |
|---|---|---|
| POST | `/api/students` | Add Student |
| GET | `/api/students` | View All Students |
| GET | `/api/students/{id}` | View Student by ID |
| PUT | `/api/students/{id}` | Update Student |
| DELETE | `/api/students/{id}` | Delete Student |

## 7. Project Structure

The project follows a simple Spring Boot Maven structure.

```text
StudentManagementRESTAPI/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/studentmanagement/
│       │       │
│       │       ├── StudentManagementApplication.java
│       │       │
│       │       ├── model/
│       │       │   └── Student.java
│       │       │
│       │       └── controller/
│       │           └── StudentController.java
│       │
│       └── resources/
│           └── application.properties
│
├── screenshots/
│   ├── POST.png
│   ├── GET_ALL.png
│   ├── GET_BY_ID.png
│   ├── PUT.png
│   └── DELETE.png
│
├── pom.xml
├── README.md
└── Assignment_Report.pdf
```

## 8. How to Run the Project

Follow these steps to run the application:

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Step 2: Open the Project

Open the project using NetBeans or IntelliJ IDEA.

### Step 3: Configure Maven

Allow Maven to download and configure the required dependencies.

### Step 4: Run the Application

Run the main Spring Boot application class:

`StudentManagementApplication.java`

### Step 5: Access the REST API

The application will normally run on:

```text
http://localhost:8080
```

The student API base URL is:

```text
http://localhost:8080/api/students
```

## 9. API Testing Using Postman

Postman is used to test all five REST API operations.

The following tests are performed:

1. POST – Add a new student.
2. GET – Retrieve all students.
3. GET by ID – Retrieve a specific student.
4. PUT – Update existing student information.
5. DELETE – Delete a student.

### Postman Testing Screenshots

The following screenshots demonstrate the API testing results.

| Operation | Screenshot |
|---|---|
| Add Student (POST) | `screenshots/POST.png` |
| View All Students (GET) | `screenshots/GET_ALL.png` |
| View Student by ID (GET) | `screenshots/GET_BY_ID.png` |
| Update Student (PUT) | `screenshots/PUT.png` |
| Delete Student (DELETE) | `screenshots/DELETE.png` |

## 10. HTTP Status Codes

The application may use the following HTTP status codes:

| Status Code | Meaning |
|---|---|
| 200 OK | Request successful |
| 201 Created | New student successfully created |
| 204 No Content | Student successfully deleted |
| 404 Not Found | Student does not exist |
| 400 Bad Request | Invalid request data |

## 11. Advantages of This Project

- Simple and easy to understand.
- Demonstrates basic REST API development.
- Uses standard HTTP methods.
- Supports complete CRUD operations.
- Allows API testing through Postman.
- Provides a foundation for future database integration.

## 12. Future Improvements

The project can be improved in the future by adding:

- MySQL database integration.
- Spring Data JPA.
- Student information validation.
- Exception handling.
- Search students by department.
- Pagination and sorting.
- Authentication and authorization.

## 13. Learning Outcomes

After completing this project, I learned:

- How to create a Spring Boot application.
- How to develop REST APIs using `@RestController`.
- How to handle HTTP requests.
- How to perform CRUD operations.
- How to exchange data using JSON.
- How to test API endpoints using Postman.
- How to organize a Spring Boot Maven project.

## 14. Conclusion

The Student Management REST API project demonstrates how to develop a basic RESTful web application using Java and Spring Boot.

Through this project, the fundamental CRUD operations were implemented to manage student information. Postman was used to test the API endpoints and verify their functionality.

Overall, this project helped me understand the basics of RESTful web services, Spring Boot application development, and backend API testing.

---

## 15. Student Information

**Project Title:** Student Management REST API Using Spring Boot

**Developed By:** Samir Tahrian

**Student ID:** IT24007

**Department:** Information and Communication Technology (ICT)

**Semester:** 5th

**University:** Mawlana Bhashani Science and Technology University (MBSTU)

**Course:** Spring Boot / RESTful Application Assignment
