# Payment Gateway Simulator (Task 8)

A modular payment processing system that demonstrates Java's Interface capabilities. It simulates a checkout process where the user can dynamically switch between Credit Card and UPI payments.

## Architecture Design

* **PaymentProcessor (Interface):** Defines the strict rule that every payment method *must* have a `processPayment()` function.
* **CreditCardPayment & UPIPayment:** The actual classes that do the work. They implement the interface differently (Polymorphism).
* **Refundable (Interface):** A second interface implemented only by `CreditCardPayment`. This shows how Java handles **Multiple Inheritance** (a class implementing multiple interfaces).

## Interview Question Answers

**1. Interface vs Abstract Class?**
* An **Interface** is like a contract. It tells a class *what* to do, but not *how*. (e.g., "You must have a `pay()` method").
* An **Abstract Class** is like a blueprint. It can define *some* common logic (like a `transactionID` variable) while leaving other parts empty for subclasses to finish.

**2. Why is abstraction important?**
It hides complexity. When you swipe a card, you don't need to know the binary code sent to the bank; you just need to know "Payment Approved." Abstraction lets us focus on the "What" instead of the complicated "How."

**3. Can interfaces have methods?**
Yes! Historically they were abstract only. Since Java 8, interfaces can have `default` and `static` methods with code in them.

**4. Multiple Inheritance in Java?**
Java **does not** support multiple inheritance with Classes (extends A, B). However, it **does** support it with Interfaces (implements A, B). My code demonstrates this: `CreditCardPayment` implements both `PaymentProcessor` and `Refundable`.

**5. Real-world use of interfaces?**
JDBC (Java Database Connectivity). Java defines an interface `Driver`, and database companies (MySQL, Oracle) write their own implementations. The Java code doesn't care which one is used; it just calls the interface methods.

## Sample Output

```text
==========================================
       SECURE PAYMENT GATEWAY SYSTEM      
==========================================
Enter amount to pay: INR 1500

Select Payment Method:
1. Credit Card (Visa/Mastercard)
2. UPI (GPay/PhonePe)
Choice: 1

--- Initiating Transaction ---
Connecting to Card Network...
Credit Card Payment Successful: INR 1500.0
   [Log]: Auth Code: 482103

[System]: This payment method supports auto-refunds.
Refund of INR 1500.0 initiated to Card Source.