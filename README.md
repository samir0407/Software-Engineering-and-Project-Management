# SPRING BOOT COGNITIVE SKILLS ASSESSMENT

---

# Q1. FRAMEWORK BASICS (MAIN CLASS)

## Given Code

```java
package com.example.demo;

public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class);
    }
}
```

**Task:** Find the errors. Why will this app fail to start as a Spring Boot application?

## Answer

### Identified Errors

1. Missing `@SpringBootApplication` annotation.
2. Missing import statement for `SpringApplication`.
3. The `args` parameter is not passed to the `run()` method.

### Corrected Code

```java
package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
```

### Explanation

The application will fail to start properly because the `@SpringBootApplication` annotation is missing. This annotation enables component scanning, auto-configuration, and configuration support. The `args` parameter should also be passed to the `run()` method.

---

# Q2. ANNOTATION: STEREOTYPES

## Given Code

```java
@Repository
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public List<Order> findAll() {
        return orderRepository.findAll();
    }
}

public class OrderRepository {

    public List<Order> findAll() {
        return new ArrayList<>();
    }
}
```

**Task:** Identify the annotation misuse and explain why `OrderRepository` cannot be injected.

## Answer

### Identified Errors

1. `OrderService` is incorrectly annotated with `@Repository`.
2. `OrderRepository` is not annotated as a Spring Bean.
3. Spring cannot inject `OrderRepository` because it is not managed by the Spring container.

### Corrected Code

```java
@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public List<Order> findAll() {
        return orderRepository.findAll();
    }
}

@Repository
public class OrderRepository {

    public List<Order> findAll() {
        return new ArrayList<>();
    }
}
```

### Explanation

Business logic classes should use `@Service`, while data access classes should use `@Repository`. Since `OrderRepository` is not registered as a Spring Bean, dependency injection fails.

---

# Q3. DEPENDENCY INJECTION

## Given Code

```java
@Service
public class PaymentService {

    @Autowired
    private PaymentGateway gateway;

    public PaymentService() {
        gateway.init();
    }
}
```

**Task:** What runtime error occurs and why? Give two ways to fix it.

## Answer

### Runtime Error

```text
NullPointerException
```

### Why It Happens

The constructor executes before Spring performs field injection. Therefore, `gateway` is still `null` when `gateway.init()` is called.

### Solution 1: Constructor Injection

```java
@Service
public class PaymentService {

    private final PaymentGateway gateway;

    public PaymentService(PaymentGateway gateway) {
        this.gateway = gateway;
        gateway.init();
    }
}
```

### Solution 2: Lifecycle Callback

```java
@Service
public class PaymentService {

    @Autowired
    private PaymentGateway gateway;

    @PostConstruct
    public void init() {
        gateway.init();
    }
}
```

### Explanation

Constructor injection guarantees that dependencies are available when the object is created. Alternatively, `@PostConstruct` ensures initialization occurs after dependency injection.

---

# Q4. DEPENDENCY INJECTION: AMBIGUITY

## Given Code

```java
public interface Notifier {
    void send(String msg);
}

@Component
public class EmailNotifier implements Notifier {

    public void send(String msg) {
        // email
    }
}

@Component
public class SmsNotifier implements Notifier {

    public void send(String msg) {
        // sms
    }
}

@Service
public class AlertService {

    private final Notifier notifier;

    public AlertService(Notifier notifier) {
        this.notifier = notifier;
    }
}
```

**Task:** What exception is thrown at startup? Explain the cause and provide two fixes.

## Answer

### Exception

```text
NoUniqueBeanDefinitionException
```

### Cause

Spring finds two beans implementing the `Notifier` interface:

- `EmailNotifier`
- `SmsNotifier`

Because both satisfy the dependency, Spring cannot determine which bean should be injected.

### Fix 1: Use @Qualifier

```java
public AlertService(
        @Qualifier("emailNotifier")
        Notifier notifier) {

    this.notifier = notifier;
}
```

### Fix 2: Use @Primary

```java
@Component
@Primary
public class EmailNotifier implements Notifier {

    public void send(String msg) {
        // email
    }
}
```

### Explanation

`@Qualifier` explicitly selects a bean, while `@Primary` makes one bean the default choice.

---

# Q5. IoC: BEAN CONFIGURATION

## Given Code

```java
@Configuration
public class AppConfig {

    @Bean
    public DataSource dataSource() {
        return new HikariDataSource();
    }
}

@Service
public class ReportService {

    public void run() {

        DataSource ds =
                new AppConfig().dataSource();

        // use ds
    }
}
```

**Task:** Explain what violates the IoC principle and how to correct it.

## Answer

### Problem

```java
new AppConfig().dataSource()
```

creates a new object manually instead of using Spring's IoC container.

### Why It Violates IoC

- Bypasses Spring container management.
- Can create multiple instances of the bean.
- Prevents Spring from managing the bean lifecycle.
- Reduces maintainability and testability.

### Corrected Code

```java
@Service
public class ReportService {

    private final DataSource dataSource;

    public ReportService(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void run() {

        // use dataSource

    }
}
```

### Explanation

The bean should be injected by Spring rather than created manually. This allows the container to manage the bean lifecycle and reuse the same instance.

---

# Q6. JPA: ENTITY MAPPING

## Given Code

```java
@Entity
public class Student {

    private Long id;

    private String name;

    @Column(name = "email")
    private String email

    public Student() {
    }
}
```

**Task:** Find at least three errors.

## Answer

### Identified Errors

1. Missing `@Id` annotation.
2. Missing primary key configuration.
3. Missing semicolon after `email`.
4. Missing getters and setters.
5. Missing `@GeneratedValue` strategy.

### Corrected Code

```java
@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "email")
    private String email;

    public Student() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
```

### Explanation

Every JPA entity must have a primary key. The missing semicolon causes a compilation error, and an ID generation strategy should be defined.

---

# Q7. JPA: REPOSITORY

## Given Code

```java
@Repository
public class StudentRepository extends JpaRepository<Student> {

    List<Student> findByNameAndAge(String name);
}
```

**Task:** Identify the errors and rewrite correctly.

## Answer

### Identified Errors

1. Repository should be an interface, not a class.
2. `JpaRepository` requires two generic parameters.
3. The method name indicates both `name` and `age`, but only one parameter is provided.

### Corrected Code

```java
@Repository
public interface StudentRepository
        extends JpaRepository<Student, Long> {

    List<Student> findByNameAndAge(
            String name,
            Integer age);
}
```

### Explanation

Spring Data JPA repositories are typically interfaces. The query method parameters must match the fields referenced in the method name.

---

# Q8. JDBC

## Given Code

```java
public List<String> getNames(String city) throws SQLException {

    Connection conn =
            DriverManager.getConnection(url, user, pass);

    Statement stmt =
            conn.createStatement();

    ResultSet rs =
            stmt.executeQuery(
                "SELECT name FROM users WHERE city = '" + city + "'");

    List<String> names = new ArrayList<>();

    while (rs.next()) {
        names.add(rs.getString("name"));
    }

    return names;
}
```

**Task:** Identify two major problems and rewrite using safe practices.

## Answer

### Problem 1: SQL Injection

The SQL query is built using string concatenation, making it vulnerable to SQL injection attacks.

### Problem 2: Resource Management

The `Connection`, `Statement`, and `ResultSet` objects are never closed, which may cause resource leaks.

### Corrected Code

```java
public List<String> getNames(String city)
        throws SQLException {

    List<String> names = new ArrayList<>();

    String sql =
            "SELECT name FROM users WHERE city = ?";

    try (
            Connection conn =
                    DriverManager.getConnection(url, user, pass);

            PreparedStatement stmt =
                    conn.prepareStatement(sql)
    ) {

        stmt.setString(1, city);

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            names.add(rs.getString("name"));
        }
    }

    return names;
}
```

### Explanation

`PreparedStatement` prevents SQL injection, and `try-with-resources` automatically closes database resources.

---

# Q9. REST API: CONTROLLER

## Given Code

```java
@Controller
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/{id}")
    public User getUser(Long id) {
        return userService.findById(id);
    }

    @PostMapping
    public User create(User user) {
        return userService.save(user);
    }
}
```

**Task:** Find the errors. Why will GET and POST requests not behave as expected?

## Answer

### Identified Errors

1. `@Controller` should be `@RestController`.
2. Missing `@PathVariable` annotation.
3. Missing `@RequestBody` annotation.

### Corrected Code

```java
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/{id}")
    public User getUser(
            @PathVariable Long id) {

        return userService.findById(id);
    }

    @PostMapping
    public User create(
            @RequestBody User user) {

        return userService.save(user);
    }
}
```

### Explanation

Without `@PathVariable`, Spring cannot bind the URL parameter to `id`.

Without `@RequestBody`, Spring cannot convert the JSON request body into a `User` object.

`@RestController` ensures the response is returned as JSON.

---

# Q10. REST API: HTTP SEMANTICS AND ERROR HANDLING

## Given Code

```java
@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductRepository repo;

    @GetMapping("/{id}")
    public Product get(
            @PathVariable Long id) {

        return repo.findById(id).get();
    }

    @PostMapping("/delete/{id}")
    public String delete(
            @PathVariable Long id) {

        repo.deleteById(id);
        return "deleted";
    }
}
```

**Task:** Identify three design/code problems and rewrite properly.

## Answer

### Problem 1: Unsafe Optional Handling

```java
repo.findById(id).get();
```

This may throw:

```text
NoSuchElementException
```

if the product does not exist.

### Problem 2: Incorrect HTTP Method

```java
@PostMapping("/delete/{id}")
```

A delete operation should use the HTTP `DELETE` method.

### Problem 3: Improper Response Status Codes

Returning a plain string does not follow RESTful API standards and does not provide meaningful HTTP status codes.

### Corrected Code

```java
@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductRepository repo;

    @GetMapping("/{id}")
    public ResponseEntity<Product> get(
            @PathVariable Long id) {

        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        repo.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
```

### Explanation

- Return `404 Not Found` when a product does not exist.
- Use `DELETE` for delete operations.
- Return `204 No Content` after successful deletion.

---

# Conclusion

This assessment identified and corrected common Spring Boot issues related to Framework Configuration, Dependency Injection, IoC, JPA Entity Mapping, Spring Data JPA Repositories, JDBC Security, REST API Development, and HTTP Error Handling. The proposed solutions follow Spring Boot best practices and improve application reliability, maintainability, and security.
