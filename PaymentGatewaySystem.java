import java.util.Scanner;
import java.util.Random;

/**
 * TASK 8: Payment Gateway Simulator
 * Demonstrates: Interfaces, Abstraction, Loose Coupling, and Multiple Inheritance.
 */
public class PaymentGatewaySystem {

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("       SECURE PAYMENT GATEWAY SYSTEM      ");
        System.out.println("==========================================");

        Scanner scanner = new Scanner(System.in);
        
        // 1. Select Payment Amount
        System.out.print("Enter amount to pay: INR ");
        double amount = scanner.nextDouble();

        // 2. Select Payment Mode (7. Switch payment modes dynamically)
        System.out.println("\nSelect Payment Method:");
        System.out.println("1. Credit Card (Visa/Mastercard)");
        System.out.println("2. UPI (GPay/PhonePe)");
        System.out.print("Choice: ");
        int choice = scanner.nextInt();

        // 4. Apply loose coupling: The reference is the Interface, not the class.
        PaymentProcessor processor = null;

        switch (choice) {
            case 1:
                processor = new CreditCardPayment();
                break;
            case 2:
                processor = new UPIPayment();
                break;
            default:
                System.out.println("Invalid choice. Transaction cancelled.");
                return;
        }

        // Execute Payment
        if (processor != null) {
            System.out.println("\n--- Initiating Transaction ---");
            processor.processPayment(amount);
        }

        // 5. Demonstrate multiple inheritance: Check if the method supports Refunds
        if (processor instanceof Refundable) {
            System.out.println("\n[System]: This payment method supports auto-refunds.");
            ((Refundable) processor).processRefund(amount);
        }

        scanner.close();
    }
}

// --- INTERFACE DEFINITIONS ---

// 1. Design a Payment interface
interface PaymentProcessor {
    void processPayment(double amount);
}

// Second interface to demonstrate "Multiple Inheritance"
interface Refundable {
    void processRefund(double amount);
}

// --- CONCRETE IMPLEMENTATIONS ---

// 2. Implement multiple payment modes
// 5. Demonstrate multiple inheritance (Implements TWO interfaces)
class CreditCardPayment implements PaymentProcessor, Refundable {
    
    @Override
    public void processPayment(double amount) {
        System.out.println("Connecting to Card Network...");
        // 6. Handle invalid cases (Simulating a random failure)
        if (amount > 50000) {
            System.out.println("Transaction Failed: Card limit exceeded.");
        } else {
            System.out.println("Credit Card Payment Successful: INR " + amount);
            // 8. Add meaningful logs
            System.out.println("   [Log]: Auth Code: " + new Random().nextInt(999999));
        }
    }

    @Override
    public void processRefund(double amount) {
        System.out.println("Refund of INR " + amount + " initiated to Card Source.");
    }
}

class UPIPayment implements PaymentProcessor {
    
    @Override
    public void processPayment(double amount) {
        System.out.println("Opening UPI App...");
        System.out.println("Verifying VPA (Virtual Payment Address)...");
        
        if (amount <= 0) {
             System.out.println("Error: Invalid amount.");
        } else {
            System.out.println("UPI Transfer Successful: INR " + amount);
            System.out.println("   [Log]: Transaction ID: UPI" + System.currentTimeMillis());
        }
    }
}