# Assignment: Creational Singleton Pattern

**Name:** MD Samir Tahrian  
**Student ID:** IT 24007  
**Department:** Information and Communication Technology (ICT)  
**University:** Mawlana Bhashani Science and Technology University  

---

## 1. Introduction

Singleton Pattern is one of the important design patterns in Java. It belongs to the Creational Design Pattern category.

It is used when we need only one object of a class in an application.

For example, instead of creating multiple database managers, we can create one object and use it from different parts of the application.

## 2. Definition of Singleton Pattern

Singleton Pattern is a creational design pattern that ensures a class has only one instance and provides a common way to access that instance.

**In simple words:** Singleton Pattern means creating only one object of a class and using the same object whenever needed.

## 3. How Singleton Pattern Works

Singleton Pattern works in three simple steps:

1. Make the constructor private so that other classes cannot create objects directly.
2. Create a static variable to store the single object.
3. Create a public static method to return the same object whenever needed.

## 4. Basic Characteristics

- Only one object is created from a class.
- The constructor is private.
- A static variable stores the object.
- A static method provides access to the object.
- The same object is shared throughout the application.

## 5. Basic Difference

| Normal Class | Singleton Class |
|---|---|
| Can create multiple objects. | Creates only one object. |
| Usually has a public constructor. | Has a private constructor. |
| Each object can have separate data. | All users share the same instance. |
| Creates new objects when needed. | Reuses the same object. |

## 6. Advantages of Singleton Pattern

1. **Single Instance:** It ensures that only one object is created.
2. **Memory Saving:** It avoids unnecessary object creation.
3. **Global Access:** Different parts of the application can access the same object.
4. **Resource Management:** It helps manage shared resources.
5. **Easy to Use:** It provides a simple way to access a shared object.

## 7. Disadvantages of Singleton Pattern

1. **Global State:** Many classes share the same object, which can make the program difficult to manage.
2. **Testing Problems:** It can make unit testing difficult.
3. **Thread Safety:** Without proper implementation, multiple threads may create multiple objects.
4. **Tight Coupling:** Other classes can become highly dependent on the Singleton class.
5. **Limited Flexibility:** Replacing or modifying the shared object can be difficult.

## 8. 5W's of Singleton Pattern

### 1. What is Singleton Pattern?
Singleton Pattern is a design pattern that allows only one object of a class.

### 2. Why is Singleton Pattern used?
It is used to avoid creating multiple objects and to share one common object.

### 3. When is Singleton Pattern used?
It is used when an application needs only one shared object.

### 4. Where is Singleton Pattern used?
It is commonly used in database managers, logging systems, configuration managers, and application settings.

### 5. Who uses Singleton Pattern?
Software developers use this pattern when they need only one shared instance in an application.

## 9. Java Example of Singleton Pattern

The following is a simple Java example:

```java
class Singleton {

    private static Singleton instance;

    private Singleton() {
        System.out.println("Singleton Object Created");
    }

    public static Singleton getInstance() {

        if (instance == null) {
            instance = new Singleton();
        }

        return instance;
    }
}

public class Main {

    public static void main(String[] args) {

        Singleton obj1 = Singleton.getInstance();
        Singleton obj2 = Singleton.getInstance();

        System.out.println(obj1 == obj2);
    }
}
```

### Output

```text
Singleton Object Created
true
```

### Explanation

- `private static Singleton instance;` stores the single object.
- `private Singleton()` prevents direct object creation.
- `getInstance()` creates the object only if it does not already exist.
- `obj1` and `obj2` receive the same object.
- The output `true` means both variables refer to the same object.

**Note:** This is a basic Singleton implementation. In a multithreaded application, additional thread-safety measures are required.

## 10. Real-Life Example of Singleton Pattern

### Example 1: University Database Manager

Imagine a university management system.

A university has many students and teachers. They all need to access the same university database.

Instead of creating a new database manager for every student or teacher, the system can use one common Database Connection Manager.

**How it works:**

1. The system creates one Database Manager object.
2. Students and teachers use the same manager.
3. No new manager object is created every time.
4. Everyone accesses the database through that shared manager.

This is similar to the Singleton Pattern because everyone uses the same object.

### Example 2: University Library

Imagine a university library has one central book record manager.

Whenever a student borrows or returns a book, the library staff uses the same manager to update the book records.

The library does not need a new manager for every student.

This is also similar to the Singleton Pattern.

**Why is it Singleton?**

- Only one shared manager is used.
- Everyone accesses the same manager.
- Unnecessary object creation is avoided.

**Easy Explanation:** Singleton Pattern is like having one common manager that everyone uses instead of creating a new manager for each person.

## 11. Conclusion

Singleton Pattern is an important creational design pattern in Java. It ensures that a class has only one instance and provides a common way to access that instance.

It is useful for managing shared resources and avoiding unnecessary object creation.

However, it should be used carefully because it can create testing and maintenance problems.

**In short: One Class = One Object = Shared Access.**

---

**End of Assignment**
