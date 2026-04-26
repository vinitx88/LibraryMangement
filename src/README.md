# Library Management System

## Overview

This project is a Java-based Library Management System designed to manage books, patrons, and lending operations. It demonstrates strong use of Object-Oriented Programming (OOP), SOLID principles, and design patterns.

---

## Features

### Book Management

* Add, remove, and update books
* Search books by:

    * Title
    * Author
    * ISBN

### Patron Management

* Add and manage library members
* Track borrowing history

### Lending System

* Checkout books
* Return books
* Track availability

---

## Design Patterns Used

### Strategy Pattern

Used for flexible search functionality:

* TitleSearchStrategy
* AuthorSearchStrategy
* IsbnSearchStrategy

### Factory Pattern

* SearchStrategyFactory dynamically provides the correct search strategy

### Observer Pattern

* Notification system for events like book availability

---

## SOLID Principles

* **Single Responsibility Principle**
  Separate classes for models, services, and repositories

* **Open/Closed Principle**
  New search strategies can be added without modifying existing code

* **Dependency Inversion Principle**
  Services depend on abstractions (interfaces), not concrete implementations

---

## Project Structure

```
com.library
├── model
├── repository
├── service
├── strategy
├── factory
├── observer
├── util
└── Main.java
```

---

## How to Run

1. Clone the repository
2. Open in IntelliJ / any Java IDE
3. Run `Main.java`
