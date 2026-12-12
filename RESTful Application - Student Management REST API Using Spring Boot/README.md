# Student Management REST API Using Spring Boot

**A RESTful Web Application for Managing Student Information Using Java and Spring Boot**

---

## 1. Introduction

The Student Management REST API is a simple backend web application developed using Java and the Spring Boot framework. The main purpose of this project is to manage student information through RESTful web services.

In an educational institution, student information needs to be stored, accessed, updated, and deleted when necessary. Managing this information manually can be time-consuming. A Student Management System helps make these operations easier and more organized.

This project provides a set of REST API endpoints that allow users to perform different operations on student records. These operations include adding new students, viewing all students, searching for a specific student, updating existing information, and deleting student records.

The application uses JSON (JavaScript Object Notation) as the data exchange format. Postman is used to send HTTP requests and test the API responses.

For this assignment, student information can be stored temporarily using Java's ArrayList. A database is not required.

## 2. Project Objectives

The main objectives of this project are to understand and implement the basic concepts of RESTful web services using Spring Boot.

The specific objectives are:

1. To create a Spring Boot application using Maven.
2. To understand the structure of a Spring Boot project.
3. To create a Student Model class for representing student information.
4. To develop REST API endpoints using `@RestController`.
5. To implement CRUD operations for managing student records.
6. To understand the role of HTTP methods such as GET, POST, PUT, and DELETE.
7. To exchange information between the client and server using JSON.
8. To test REST API endpoints using Postman.
9. To understand how backend applications process HTTP requests and return responses.

## 3. Technologies and Tools Used

The project uses the following technologies and development tools.

| Technology | Description | Purpose |
|---|---|---|
| Java | Object-oriented programming language | Writing application logic |
| Spring Boot | Java-based application framework | Creating the backend application |
| Spring Web | Spring framework module | Developing REST APIs |
| Maven | Build and dependency management tool | Managing project dependencies |
| Postman | API testing platform | Sending requests and checking responses |
| JSON | Lightweight data-interchange format | Exchanging student information |
| ArrayList | Java collection class | Temporarily storing student records |
| GitHub | Code hosting platform | Storing and sharing project source code |

### Why Spring Boot?

Spring Boot makes it easier to develop Java-based web applications. It provides automatic configuration and built-in support for web development.

Using Spring Boot, developers can create REST APIs without manually configuring every part of the web application.

### Why Postman?

Postman allows developers to send HTTP requests to API endpoints and examine the returned responses.

It helps verify whether the API operations are working correctly without requiring a separate frontend application.

## 4. Understanding RESTful Web Services

REST stands for Representational State Transfer. It is an architectural style used to design web services that communicate over HTTP.

A REST API allows different applications to communicate with each other through standard HTTP methods.

In this project, Postman acts as the client, while the Spring Boot application acts as the server.

The client sends a request to a specific API endpoint. The server processes the request, performs the required operation, and sends a response back to the client.

### How the REST API Works

The general communication process is:

1. The client sends an HTTP request to the server.
2. The request reaches the appropriate REST Controller.
3. The controller processes the requested operation.
4. The application accesses or modifies the student data.
5. The server returns an appropriate HTTP response.
6. The client receives the response in JSON format when applicable.

### Basic Communication Diagram

```text
        CLIENT
        Postman
           |
           |
      HTTP Request
           |
           v
   Spring Boot Server
           |
           v
    StudentController
           |
           v
     Student Data
       (ArrayList)
           |
           v
    Process Request
           |
           v
      HTTP Response
           |
           v
        CLIENT
        Postman
```

This diagram represents the basic communication process between Postman and the Spring Boot application.

## 5. Student Information Model

A Student Model represents the structure of student information in the application.

In this project, each student contains five attributes.

| Attribute | Data Type | Description |
|---|---|---|
| id | String | Unique student identification number |
| name | String | Full name of the student |
| email | String | Student's email address |
| department | String | Academic department |
| semester | String | Current semester |

### Sample Student Information

The following information is used as an example student record in this project.

```json
{
  "id": "IT24007",
  "name": "Samir Tahrian",
  "email": "samir1002@gmail.com",
  "department": "ICT",
  "semester": "5th"
}
```

### Explanation of Student Attributes

- **ID:** Identifies a particular student. The ID is stored as a String because it contains both letters and numbers.
- **Name:** Stores the student's full name.
- **Email:** Stores the student's email address.
- **Department:** Represents the academic department of the student.
- **Semester:** Indicates the student's current academic semester.

The Student Model helps organize student information in a consistent structure.

## 6. CRUD Operations

CRUD stands for Create, Read, Update, and Delete.

These are the four basic operations used to manage information in an application.

This project implements CRUD functionality through five REST API endpoints.

### 6.1 Create – Add a New Student

The Create operation is used to insert a new student record into the application.

In this project, the HTTP POST method is used to add student information.

**API Details:**

- HTTP Method: POST
- Endpoint: `/api/students`
- Purpose: Add a new student.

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

**Explanation:**

When the client sends a POST request, the application receives the student information in JSON format.

The controller converts the incoming JSON data into a Student object and stores it in the ArrayList.

After successful creation, the application returns the newly added student information.

### 6.2 Read – View All Students

The Read operation is used to retrieve existing student records.

The HTTP GET method is used to retrieve all available student information.

**API Details:**

- HTTP Method: GET
- Endpoint: `/api/students`
- Purpose: Display all students.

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

**Explanation:**

When the client sends a GET request to `/api/students`, the controller retrieves all student records from the ArrayList.

The application then returns the student records as a JSON array.

If multiple students are stored, all available records will be returned.

### 6.3 Read – View Student by ID

This operation retrieves the information of a specific student using their unique student ID.

**API Details:**

- HTTP Method: GET
- Endpoint: `/api/students/{id}`
- Example: `/api/students/IT24007`
- Purpose: Find a particular student.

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

**Explanation:**

The client sends a GET request with the required student ID.

The controller searches the ArrayList and checks whether a student with the specified ID exists.

If the student is found, the application returns that student's information.

If no matching student is found, the application should return an appropriate error response, such as 404 Not Found.

### 6.4 Update – Modify Student Information

The Update operation is used to change the information of an existing student.

The HTTP PUT method is used to update a student record.

**API Details:**

- HTTP Method: PUT
- Endpoint: `/api/students/{id}`
- Example: `/api/students/IT24007`
- Purpose: Update existing student information.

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

**Expected Response:**

```json
{
  "id": "IT24007",
  "name": "Samir Tahrian",
  "email": "samir1002@gmail.com",
  "department": "ICT",
  "semester": "6th"
}
```

**Explanation:**

The client sends a PUT request with the student ID in the URL and the updated information in the request body.

The controller searches for the existing student.

If the student is found, the application updates the existing information with the new information and returns the updated record.

If the student does not exist, the application should return 404 Not Found.

### 6.5 Delete – Remove a Student

The Delete operation is used to remove an existing student record.

The HTTP DELETE method is used for this purpose.

**API Details:**

- HTTP Method: DELETE
- Endpoint: `/api/students/{id}`
- Example: `/api/students/IT24007`
- Purpose: Delete a student.

**Expected Response:**

```text
Student deleted successfully.
```

**Explanation:**

The client sends a DELETE request with the student ID.

The controller searches for the student in the ArrayList.

If the student exists, the application removes that record from the collection.

If the student is not found, the application returns an appropriate error response.

## 7. API Endpoint Summary

The following table summarizes all five API endpoints.

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/students` | Add a new student |
| GET | `/api/students` | Retrieve all students |
| GET | `/api/students/{id}` | Retrieve a student by ID |
| PUT | `/api/students/{id}` | Update student information |
| DELETE | `/api/students/{id}` | Delete a student |

### Difference Between HTTP Methods

| Method | Main Purpose | Example |
|---|---|---|
| POST | Create new data | Add a student |
| GET | Retrieve data | View students |
| PUT | Update existing data | Change semester |
| DELETE | Remove data | Delete a student |

These HTTP methods allow the application to perform different operations through a common API structure.

## 8. Project Structure

A Spring Boot Maven project follows a standard directory structure.

The following is the proposed structure for this project:

```text
StudentManagementRESTAPI/
│
├── src/
│   └── main/
│       │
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

### Explanation of Important Files

**1. StudentManagementApplication.java**

This is the main class of the Spring Boot application.

It contains the `main()` method and the `@SpringBootApplication` annotation.

The application starts executing from this class.

**2. Student.java**

This class represents the Student Model.

It contains the five student attributes: ID, Name, Email, Department, and Semester.

It also provides constructors, getters, and setters to access and modify student information.

**3. StudentController.java**

This class handles incoming HTTP requests.

It uses the `@RestController` annotation to define REST API endpoints.

It contains the methods responsible for adding, retrieving, updating, and deleting student records.

**4. application.properties**

This file contains application configuration properties.

For example, the server port can be configured here.

**5. pom.xml**

This is the Maven configuration file.

It contains project information, dependencies, and build configuration.

**6. screenshots/**

This folder contains the screenshots of the five API operations tested using Postman.

## 9. Understanding Important Spring Boot Annotations

Spring Boot provides annotations that make application development easier.

Some important annotations used in this project are:

### @SpringBootApplication

This annotation is placed on the main application class.

It enables Spring Boot auto-configuration and component scanning.

### @RestController

This annotation is used to create REST controllers.

It allows the controller to handle HTTP requests and return response data directly, usually as JSON.

### @RequestMapping

This annotation is used to define a common URL path for a controller or to map requests to specific paths.

For example:

`@RequestMapping("/api/students")`

### @PostMapping

This annotation maps HTTP POST requests to a controller method.

It is used to add new student information.

### @GetMapping

This annotation maps HTTP GET requests to a controller method.

It is used to retrieve student information.

### @PutMapping

This annotation maps HTTP PUT requests to a controller method.

It is used to update existing student information.

### @DeleteMapping

This annotation maps HTTP DELETE requests to a controller method.

It is used to delete student information.

### @RequestBody

This annotation converts incoming JSON request data into a Java object.

For example, it can convert student JSON data into a Student object.

### @PathVariable

This annotation extracts a value from the URL path.

For example, it extracts `IT24007` from:

`/api/students/IT24007`

These annotations help connect HTTP requests with the appropriate Java methods.

## 10. Data Storage Using ArrayList

For this assignment, a database is not mandatory.

Therefore, Java ArrayList can be used to store student information temporarily.

An ArrayList is a collection that can store multiple objects and allows elements to be added, accessed, updated, and removed.

For this project, the application stores Student objects inside an ArrayList.

**Example:**

```java
List<Student> students = new ArrayList<>();
```

When a new student is added, the Student object is inserted into the collection.

When the user requests all students, the application returns the collection.

When the user updates or deletes a student, the application searches for the matching ID and performs the requested operation.

**Important Note:** ArrayList stores data in application memory. Therefore, the student information is not permanently stored. When the Spring Boot application restarts, the previously stored data will normally be lost.

## 11. How to Run the Project

Follow the steps below to run the Student Management REST API.

### Prerequisites

Before running the project, make sure the following tools are installed:

- Java Development Kit (JDK).
- NetBeans or IntelliJ IDEA.
- Maven.
- Postman.

### Step 1: Clone the GitHub Repository

Open the terminal and execute:

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

This command downloads the project source code from GitHub.

### Step 2: Open the Project

Open NetBeans or IntelliJ IDEA.

Import or open the downloaded Maven project.

### Step 3: Download Dependencies

Maven reads the `pom.xml` file and downloads the required dependencies.

Make sure the project finishes loading successfully.

### Step 4: Run the Application

Locate the main application class:

`StudentManagementApplication.java`

Run the application.

If the application starts successfully, the embedded server will normally run on port 8080.

### Step 5: Access the API

The base application URL is:

```text
http://localhost:8080
```

The Student API URL is:

```text
http://localhost:8080/api/students
```

The API is now ready to receive HTTP requests.

## 12. API Testing Using Postman

Postman is used to test the functionality of the REST API.

Each endpoint is tested separately to verify that the application can perform the required CRUD operations.

### Testing Procedure

**Test 1: Add Student**

- Select POST from the HTTP method dropdown.
- Enter `http://localhost:8080/api/students`.
- Select Body → raw → JSON.
- Enter the student information.
- Click Send.
- Check the response.

**Test 2: View All Students**

- Select GET.
- Enter `http://localhost:8080/api/students`.
- Click Send.
- Check the returned student list.

**Test 3: View Student by ID**

- Select GET.
- Enter `http://localhost:8080/api/students/IT24007`.
- Click Send.
- Check the student information.

**Test 4: Update Student**

- Select PUT.
- Enter `http://localhost:8080/api/students/IT24007`.
- Select Body → raw → JSON.
- Enter the updated student information.
- Click Send.
- Verify the updated response.

**Test 5: Delete Student**

- Select DELETE.
- Enter `http://localhost:8080/api/students/IT24007`.
- Click Send.
- Verify the deletion response.

### Postman Testing Screenshots

The following screenshots should be included in the project repository.

| No. | Operation | Screenshot |
|---|---|---|
| 1 | Add Student (POST) | `screenshots/POST.png` |
| 2 | View All Students (GET) | `screenshots/GET_ALL.png` |
| 3 | View Student by ID (GET) | `screenshots/GET_BY_ID.png` |
| 4 | Update Student (PUT) | `screenshots/PUT.png` |
| 5 | Delete Student (DELETE) | `screenshots/DELETE.png` |

These screenshots provide visual evidence that all five API operations have been tested.

## 13. HTTP Status Codes

HTTP status codes indicate the result of an HTTP request.

The following status codes are useful for this application:

| Status Code | Meaning | Usage |
|---|---|---|
| 200 OK | Request successful | Retrieve or update a student |
| 201 Created | Resource successfully created | Add a new student |
| 204 No Content | Request successful with no response body | Delete a student |
| 400 Bad Request | Invalid request data | Incorrect input |
| 404 Not Found | Requested resource does not exist | Student ID not found |

Using appropriate status codes makes REST APIs easier to understand and use.

## 14. Advantages of the Project

The Student Management REST API provides several advantages:

1. **Simple Management:** Student information can be managed through a small set of API endpoints.
2. **Easy Communication:** REST APIs allow different applications to communicate using HTTP.
3. **Standard HTTP Methods:** The project uses POST, GET, PUT, and DELETE for different operations.
4. **JSON Data Exchange:** Student information is transferred in a lightweight JSON format.
5. **
