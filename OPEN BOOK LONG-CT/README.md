# Spring Boot Open Book CT
### Code Analysis, Error Identification and Solutions

---

## 👨‍🎓 Student Information

- **Name:** MD Samir Tahrian
- **Student ID:** IT 24007
- **Department:** Information and Communication Technology (ICT)
- **University:** Mawlana Bhashani Science and Technology University
- **Github Repo:** https://github.com/samir0407/Software-Engineering-and-Project-Management/tree/main/OPEN%20BOOK%20LONG-CT

---

# 1. Introduction

Spring Boot is a Java framework that helps developers build web applications and backend systems easily.

It provides several useful features, such as:

- Automatic Configuration
- Dependency Injection
- Inversion of Control (IoC)
- Database Connectivity
- REST API Development

This Open Book CT assignment focuses on finding errors in different Spring Boot code examples and understanding how to fix them.

There are 10 questions in this assignment. Each question covers a different concept of Spring Boot.

For every question, the main tasks are:

1. Find the mistakes in the given code.
2. Understand why those mistakes happen.
3. Explain the possible problems.
4. Write the corrected code.
5. Understand the purpose of the solution.

---

# 2. Assignment Objectives

The main objectives of this assignment are:

- To understand basic Spring Boot concepts.
- To learn how Spring Boot annotations work.
- To understand how Dependency Injection works.
- To learn how Spring manages objects using IoC.
- To understand JPA entities and repositories.
- To identify database security problems.
- To learn how to create REST APIs.
- To understand proper HTTP methods and status codes.
- To improve Java programming and debugging skills.

---

# 3. Question-by-Question Explanation

## Q1. Spring Boot Fundamentals

### What is this question about?

This question focuses on the basic structure of a Spring Boot application and how an application starts.

### Problems Identified

There are three problems in the given code:

1. The `@SpringBootApplication` annotation is missing.
2. The `SpringApplication` class is not imported.
3. The `args` parameter is not passed to the `run()` method.

### Why is it a problem?

The `@SpringBootApplication` annotation is important because it enables Spring Boot features such as auto-configuration and component scanning.

Without the correct application configuration, Spring Boot cannot properly initialize the application context.

### Solution

- Add the `@SpringBootApplication` annotation.
- Import the required Spring Boot class.
- Pass `args` to the `SpringApplication.run()` method.

### What I Learned

I learned how a Spring Boot application starts and why the main application class needs proper configuration.

---

## Q2. Stereotype Annotations

### What is this question about?

This question explains how Spring uses stereotype annotations to identify and manage different classes.

### Problems Identified

Two main problems were found:

1. `OrderService` uses `@Repository` instead of `@Service`.
2. `OrderRepository` does not have a stereotype annotation.

### Why is it a problem?

Spring uses different annotations to identify different responsibilities.

- `@Service` is used for service-layer classes.
- `@Repository` is used for database-related classes.
- `@Component` is used for general Spring-managed components.

If a class is not registered as a Spring bean, Spring cannot automatically manage and inject that object.

### Solution

- Replace `@Repository` with `@Service` in `OrderService`.
- Add `@Repository` to `OrderRepository`.

### What I Learned

I learned the differences between `@Component`, `@Service`, and `@Repository`, and how Spring manages application components.

---

## Q3. Dependency Injection

### What is this question about?

This question focuses on Dependency Injection and the initialization order of objects in Spring.

### Problem Identified

The given code calls:

`gateway.init();`

inside the constructor of `PaymentService`.

However, the `gateway` object has not yet been injected.

### Runtime Error

`NullPointerException`

### Why is it a problem?

When the constructor executes, field-based dependency injection has not yet happened.

Therefore, the `gateway` variable is still null.

Calling a method on a null object causes a `NullPointerException`.

### Solutions

There are two solutions in the assignment.

**Solution 1: Constructor Injection**

Pass `PaymentGateway` through the constructor and assign it to the final variable.

This ensures that the dependency is available when the constructor runs.

**Solution 2: @PostConstruct**

Use the `@PostConstruct` annotation on an initialization method.

This method runs after Spring has completed dependency injection.

### What I Learned

I learned why constructor injection is useful and how the Spring bean initialization lifecycle works.

---

## Q4. Ambiguous Dependency Injection

### What is this question about?

This question explains what happens when multiple Spring beans implement the same interface.

### Problem Identified

There are two classes implementing the `Notifier` interface:

- `EmailNotifier`
- `SmsNotifier`

The `AlertService` class requires a `Notifier` object.

However, Spring cannot decide which implementation should be injected.

### Runtime Exception

`NoUniqueBeanDefinitionException`

### Why is it a problem?

Spring finds two matching beans, but the application does not specify which one should be selected.

As a result, dependency injection becomes ambiguous.

### Solutions

There are two solutions.

**Solution 1: @Qualifier**

Use `@Qualifier("emailNotifier")` to tell Spring which bean should be injected.

**Solution 2: @Primary**

Add `@Primary` to the preferred implementation.

Spring will select that bean when no specific qualifier is provided.

### What I Learned

I learned how to manage multiple implementations of an interface and how to resolve ambiguous dependency injection.

---

## Q5. IoC – Configuration

### What is this question about?

This question focuses on Inversion of Control (IoC) and how Spring manages objects.

### Problem Identified

The `ReportService` class directly creates a configuration object:

`new AppConfig().dataSource();`

### Why is it a problem?

Spring IoC is designed to manage object creation and dependency injection.

When we manually create objects, Spring cannot properly manage those instances through its container.

Possible problems include:

- Multiple instances of the same object.
- Improper bean lifecycle management.
- Missing Spring proxy functionality.
- Difficulties in maintaining the application.

### Solution

Use constructor injection to receive the `DataSource` object directly from Spring.

Spring will manage the bean and provide it to the service class.

### What I Learned

I learned why Spring IoC is important and why developers should allow Spring to manage application objects instead of creating them manually.

---

## Q6. JPA – Entities

### What is this question about?

This question explains how Java classes are mapped to database tables using JPA.

### Problems Identified

The given `Student` entity has several mistakes:

1. The `@Id` annotation is missing.
2. A semicolon is missing after the email field.
3. The primary key is not properly defined.
4. The `@GeneratedValue` annotation is missing.
5. Getter and setter methods are not included.

### Why is it a problem?

JPA needs a primary key to identify each database record.

The `@Id` annotation identifies the primary key.

The `@GeneratedValue` annotation helps generate primary key values automatically.

Getter and setter methods allow other parts of the application to access and update object properties.

### Solution

- Add `@Id` to the ID field.
- Add `@GeneratedValue(strategy = GenerationType.IDENTITY)`.
- Fix the missing semicolon.
- Add getter and setter methods.
- Keep the default constructor.

### What I Learned

I learned how to create a proper JPA entity and how Java objects are connected to database tables.

---

## Q7. JPA – Repository

### What is this question about?

This question focuses on Spring Data JPA repositories and database query methods.

### Problems Identified

There are three mistakes:

1. The repository is defined as a class instead of an interface.
2. The generic types of `JpaRepository` are incomplete.
3. The query method accepts only one parameter, but the method name requires two.

### Why is it a problem?

Spring Data JPA uses repository interfaces to provide database operations automatically.

`JpaRepository` requires two generic types:

- Entity class
- Primary key type

The method `findByNameAndAge()` searches using both name and age.

Therefore, both parameters must be provided.

### Solution

- Change the repository from a class to an interface.
- Extend `JpaRepository<Student, Long>`.
- Add both `name` and `age` parameters to the query method.

### What I Learned

I learned how Spring Data JPA repositories work and how query methods are created using method names.

---

## Q8. JDBC

### What is this question about?

This question focuses on database connectivity, SQL security, and resource management using JDBC.

### Problems Identified

There are two major problems.

**Problem 1: SQL Injection**

User input is directly added to the SQL query.

This can allow malicious SQL input to change the intended database query.

**Problem 2: Resource Leak**

The following resources are not properly closed:

- Connection
- Statement
- ResultSet

This can cause database connection and resource management problems.

### Solutions

**Solution 1: PreparedStatement**

Use `PreparedStatement` instead of directly combining user input with SQL strings.

It uses placeholders (`?`) and safely binds the user-provided values.

**Solution 2: Try-with-resources**

Use try-with-resources to automatically close database resources after use.

**Alternative: JdbcTemplate**

The assignment also demonstrates how `JdbcTemplate` can simplify database operations.

### What I Learned

I learned why database security is important and how to prevent SQL injection and resource leaks.

---

## Q9. REST API – Controller

### What is this question about?

This question explains how Spring Boot controllers handle HTTP requests.

### Problems Identified

Three problems were identified:

1. `@Controller` is used instead of `@RestController`.
2. `@PathVariable` is missing from the GET method.
3. `@RequestBody` is missing from the POST method.

### Why is it a problem?

`@RestController` is used to create REST APIs that return data directly.

`@PathVariable` connects a URL value with a method parameter.

`@RequestBody` allows Spring to convert incoming JSON request data into a Java object.

Without these annotations, the controller may not process the requests as intended.

### Solution

- Replace `@Controller` with `@RestController`.
- Add `@PathVariable` to the GET method.
- Add `@RequestBody` to the POST method.

### What I Learned

I learned how to receive URL parameters and JSON request data when developing REST APIs with Spring Boot.

---

## Q10. REST API – HTTP Methods and Error Management

### What is this question about?

This question focuses on correct HTTP methods, error handling, and response management in REST APIs.

### Problems Identified

There are three major problems.

**Problem 1: Improper Optional Handling**

The code uses:

`repo.findById(id).get();`

If the product does not exist, this can throw a `NoSuchElementException`.

**Problem 2: Wrong HTTP Method**

The code uses `@PostMapping` for deleting a product.

However, DELETE is the appropriate HTTP method for deleting resources.

**Problem 3: Inappropriate HTTP Status Codes**

The method returns a simple string instead of providing proper HTTP response information.

### Solution

- Use `ResponseEntity` to manage API responses.
- Use `map()` and `orElse()` to handle missing records.
- Use `@DeleteMapping` for deleting products.
- Check whether the product exists before deleting it.
- Return suitable HTTP status codes.

### Important HTTP Status Codes

| Status Code | Meaning |
|---|---|
| 200 OK | Request completed successfully |
| 404 Not Found | Requested resource does not exist |
| 204 No Content | Request completed successfully without a response body |

### What I Learned

I learned how to handle missing records, use the correct HTTP methods, and return meaningful status codes from REST APIs.

---

# 4. Technologies and Tools Used

| Technology | Purpose |
|---|---|
| Java | Main Programming Language |
| Spring Boot | Application Development |
| Spring Core | Dependency Injection and IoC |
| Spring Data JPA | Database Operations |
| JPA / Hibernate | Object-Relational Mapping |
| JDBC | Database Connectivity |
| REST API | Client-Server Communication |
| SQL | Database Querying |

---

# 5. Important Spring Boot Annotations

The following annotations were used throughout the assignment.

| Annotation | Purpose |
|---|---|
| `@SpringBootApplication` | Main Spring Boot application configuration |
| `@Component` | Registers a class as a Spring bean |
| `@Service` | Identifies a service-layer class |
| `@Repository` | Identifies a data-access class |
| `@Autowired` | Injects dependencies |
| `@Qualifier` | Selects a specific bean |
| `@Primary` | Defines the preferred bean |
| `@PostConstruct` | Runs an initialization method after dependency injection |
| `@Configuration` | Defines a configuration class |
| `@Bean` | Declares a Spring-managed bean |
| `@Entity` | Defines a JPA entity |
| `@Id` | Identifies the primary key |
| `@GeneratedValue` | Configures automatic ID generation |
| `@Column` | Maps a field to a database column |
| `@RestController` | Defines a REST controller |
| `@RequestMapping` | Defines a request mapping |
| `@GetMapping` | Handles GET requests |
| `@PostMapping` | Handles POST requests |
| `@DeleteMapping` | Handles DELETE requests |
| `@PathVariable` | Reads values from a URL |
| `@RequestBody` | Reads data from the request body |

---

# 6. Key Learning Outcomes

After completing all 10 questions, I gained practical knowledge of the following areas:

- Spring Boot application structure and configuration.
- Spring stereotype annotations and bean management.
- Dependency Injection and object initialization.
- Resolving multiple bean selection problems.
- Inversion of Control and configuration management.
- JPA entity and repository creation.
- Secure JDBC programming.
- SQL injection prevention.
- REST API controller development.
- HTTP methods and error management.

---

# 7. Conclusion

This Open Book CT assignment helped me understand the practical use of Spring Boot concepts through code analysis and problem-solving.

I learned how to identify programming mistakes, understand their causes, and apply suitable solutions.

The most important part of this assignment was understanding not only how to correct code but also why a particular solution is necessary.

Overall, this assignment improved my knowledge of Java, Spring Boot, database connectivity, and REST API development. These concepts will be useful in building reliable and maintainable backend applications.

---

**Assignment:** Spring Boot Open Book CT  
**Total Questions:** 10  
**Prepared By:** MD Samir Tahrian  
**Student ID:** IT 24007

