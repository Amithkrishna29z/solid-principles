# Payment System - SOLID Principles Implementation

This project demonstrates a clean, maintainable payment processing system built using SOLID principles in Java. The system supports multiple payment methods and provides a flexible architecture for future extensions.

## What are SOLID Principles?

SOLID is an acronym that represents five design principles intended to make software designs more understandable, flexible, and maintainable:

### 1. Single Responsibility Principle (SRP)
**Definition:** A class should have one and only one reason to change, meaning it should have only one job or responsibility.

**Key Points:**
- Each class should be responsible for a single functionality
- Makes code easier to understand, maintain, and test
- Reduces coupling between different parts of the system

### 2. Open/Closed Principle (OCP)
**Definition:** Software entities (classes, modules, functions, etc.) should be open for extension but closed for modification.

**Key Points:**
- You should be able to extend a class's behavior without modifying it
- Achieved through abstraction and polymorphism
- Encourages use of interfaces and abstract classes

### 3. Liskov Substitution Principle (LSP)
**Definition:** Objects of a superclass should be replaceable with objects of its subclasses without breaking the application.

**Key Points:**
- Subtypes must be substitutable for their base types
- Ensures that inheritance is used correctly
- Maintains behavioral consistency across the inheritance hierarchy

### 4. Interface Segregation Principle (ISP)
**Definition:** Clients should not be forced to depend on interfaces they don't use.

**Key Points:**
- Many specific interfaces are better than one general-purpose interface
- Reduces unnecessary dependencies
- Makes code more modular and easier to refactor

### 5. Dependency Inversion Principle (DIP)
**Definition:** High-level modules should not depend on low-level modules. Both should depend on abstractions.

**Key Points:**
- Depend on abstractions (interfaces), not concretions (implementations)
- Achieved through dependency injection
- Makes the system more flexible and testable

## SOLID Principles in This Project

### Project Structure
```
payment-system-SOLID/
├── Main.java
├── model/
│   └── PaymentRequest.java
├── payment/
│   ├── Payment.java (interface)
│   ├── UpiPayment.java
│   └── CreditCardPayment.java
├── repository/
│   ├── PaymentRepository.java (interface)
│   └── InMemoryPaymentRepository.java
└── service/
    └── PaymentService.java
```

### 1. Single Responsibility Principle (SRP) Implementation

**PaymentRequest.java** - Model class
- **Responsibility:** Encapsulates payment request data
- Contains only amount information and related getters

**PaymentService.java** - Service layer
- **Responsibility:** Coordinates payment processing logic
- Orchestrates the payment flow without implementing specific payment methods

**UpiPayment.java & CreditCardPayment.java** - Concrete implementations
- **Responsibility:** Implement specific payment logic for each payment type
- Each class handles only its own payment method

**PaymentRepository.java & InMemoryPaymentRepository.java** - Data layer
- **Responsibility:** Handle data persistence operations
- Separated from business logic

**File:** `Main.java:14-18`
```java
PaymentRequest request = new PaymentRequest(500);
Payment payment = new UpiPayment();
service.processPayment(payment, request);
```

### 2. Open/Closed Principle (OCP) Implementation

The payment system is designed to be extended without modifying existing code:

**Payment interface** (`payment/Payment.java`)
- Abstracts the payment behavior
- Allows adding new payment methods by implementing this interface

**Adding a New Payment Method:**
```java
public class PayPalPayment implements Payment {
    @Override
    public void pay(PaymentRequest request) {
        System.out.println("Paid " + request.getAmount() + " using PayPal");
    }
}
```

No changes needed to `PaymentService`, `PaymentRepository`, or existing payment classes.

**PaymentRepository interface** (`repository/PaymentRepository.java`)
- Allows switching between different storage implementations
- Can easily add `DatabasePaymentRepository`, `FilePaymentRepository`, etc.

**File:** `payment/Payment.java:5-7`
```java
public interface Payment {
    void pay(PaymentRequest request);
}
```

### 3. Liskov Substitution Principle (LSP) Implementation

All payment implementations can be used interchangeably:

**File:** `payment/UpiPayment.java:5-10`
```java
public class UpiPayment implements Payment {
    @Override
    public void pay(PaymentRequest request) {
        System.out.println("Paid " + request.getAmount() + " using UPI");
    }
}
```

**File:** `payment/CreditCardPayment.java:5-10`
```java
public class CreditCardPayment implements Payment {
    @Override
    public void pay(PaymentRequest request) {
        System.out.println("Paid " + request.getAmount() + " using Credit Card");
    }
}
```

Both `UpiPayment` and `CreditCardPayment` can be used wherever `Payment` is expected:
```java
Payment payment = new UpiPayment();     // Works
payment = new CreditCardPayment();        // Also works
```

**File:** `service/PaymentService.java:15-17`
```java
public void processPayment(Payment payment, PaymentRequest request) {
    payment.pay(request);
    repository.save(request.getAmount());
}
```

### 4. Interface Segregation Principle (ISP) Implementation

The project uses focused, minimal interfaces:

**Payment interface** - Single responsibility
- Only contains `pay()` method
- No unnecessary methods for different payment types

**PaymentRepository interface** - Single responsibility
- Only contains `save()` method
- Focused on data persistence only

**File:** `payment/Payment.java:5-7`
```java
public interface Payment {
    void pay(PaymentRequest request);
}
```

**File:** `repository/PaymentRepository.java:3-5`
```java
public interface PaymentRepository {
    void save(double amount);
}
```

Both interfaces are minimal and clients only depend on methods they actually use.

### 5. Dependency Inversion Principle (DIP) Implementation

The system depends on abstractions rather than concrete implementations:

**PaymentService depends on PaymentRepository interface:**
```java
private PaymentRepository repository;

public PaymentService(PaymentRepository repository) {
    this.repository = repository;
}
```

**Constructor injection in Main.java:**
**File:** `Main.java:11-12`
```java
PaymentRepository repository = new InMemoryPaymentRepository();
PaymentService service = new PaymentService(repository);
```

**Benefits of this design:**
- Easy to swap `InMemoryPaymentRepository` with `DatabasePaymentRepository`
- Facilitates unit testing (can mock `PaymentRepository`)
- High-level logic (`PaymentService`) doesn't depend on low-level details

**Polymorphic payment processing:**
**File:** `Main.java:16-18`
```java
Payment payment = new UpiPayment();  // Can be any Payment implementation
service.processPayment(payment, request);
```

## Running the Project

### Prerequisites
- Java Development Kit (JDK) 8 or higher

### Compile and Run
```bash
javac Main.java model/PaymentRequest.java payment/*.java repository/*.java service/*.java
java Main
```

### Expected Output
```
Paid 500.0 using UPI
Saved payment: 500.0
```

## Benefits of SOLID Implementation

1. **Maintainability:** Each class has a single responsibility, making it easier to understand and modify
2. **Extensibility:** New payment methods can be added without modifying existing code
3. **Flexibility:** Dependencies are injected, allowing easy swapping of implementations
4. **Testability:** Interfaces make it easy to create mock objects for testing
5. **Reusability:** Small, focused components can be reused in different contexts

## Future Enhancements

Thanks to SOLID principles, the following enhancements can be made easily:

1. **Add new payment methods:** PayPal, Google Pay, Apple Pay, etc.
2. **Implement database persistence:** Switch from `InMemoryPaymentRepository` to a database version
3. **Add payment validation:** Extend the system with validation logic without breaking existing code
4. **Implement payment notifications:** Add notification functionality through new interfaces
5. **Add transaction logging:** Extend the repository interface for audit trails

## Conclusion

This payment system demonstrates how SOLID principles create a robust, maintainable, and extensible codebase. Each principle addresses a specific aspect of software design quality, and together they provide a foundation for building scalable applications that can evolve with changing requirements.