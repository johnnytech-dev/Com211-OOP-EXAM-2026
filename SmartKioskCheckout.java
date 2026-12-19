// Qn.5(d) - Smart canteen / mobile-money kiosk checkout
// switch-case package menu, nested if for the student discount,
// and if...else for the wallet deduction.

import java.util.Scanner;

public class SmartKioskCheckout {

    private static final double STUDENT_DISCOUNT_RATE = 0.12;   // 12%
    private static final double DISCOUNT_THRESHOLD    = 10000;  // UGX

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // i. Menu and package selection with switch-case
        System.out.println("=========================================");
        System.out.println("     SMART KIOSK - SELECT A PACKAGE");
        System.out.println("=========================================");
        System.out.println("1. Data Bundle   - UGX  5,000");
        System.out.println("2. Voice Combo   - UGX 10,000");
        System.out.println("3. Fiber Top-Up  - UGX 25,000");
        System.out.print("Enter choice (1-3): ");
        int choice = input.nextInt();

        String packageName;
        double price;

        switch (choice) {
            case 1:
                packageName = "Data Bundle";
                price = 5000;
                break;
            case 2:
                packageName = "Voice Combo";
                price = 10000;
                break;
            case 3:
                packageName = "Fiber Top-Up";
                price = 25000;
                break;
            default:
                System.out.println("Invalid choice. Exiting kiosk...");
                input.close();
                return;   // exit the program
        }

        System.out.printf("Selected: %s at UGX %,.2f%n", packageName, price);

        // ii. Student verification status and wallet balance
        System.out.print("Are you a verified student? (true/false): ");
        boolean isVerifiedStudent = input.nextBoolean();

        System.out.print("Enter wallet balance (UGX): ");
        double walletBalance = input.nextDouble();

        // iii. Nested if: 12% discount only for a verified student AND price >= UGX 10,000
        double discount = 0.0;
        if (isVerifiedStudent) {
            if (price >= DISCOUNT_THRESHOLD) {
                discount = price * STUDENT_DISCOUNT_RATE;
                System.out.println("12% student discount applied.");
            } else {
                System.out.println("Student discount applies only to packages of UGX 10,000 or more.");
            }
        } else {
            System.out.println("No student discount (not a verified student).");
        }

        double payable = price - discount;

        System.out.println("-----------------------------------------");
        System.out.printf("Package price   : UGX %,12.2f%n", price);
        System.out.printf("Discount        : UGX %,12.2f%n", discount);
        System.out.printf("Amount payable  : UGX %,12.2f%n", payable);
        System.out.printf("Wallet balance  : UGX %,12.2f%n", walletBalance);
        System.out.println("-----------------------------------------");

        // iv. if...else: deduct from wallet or warn about insufficient funds
        if (walletBalance >= payable) {
            walletBalance = walletBalance - payable;
            System.out.println("Payment successful! " + packageName + " activated.");
            System.out.printf("New wallet balance: UGX %,.2f%n", walletBalance);
        } else {
            double shortfall = payable - walletBalance;
            System.out.println("WARNING: Insufficient funds!");
            System.out.printf("You need UGX %,.2f more to buy %s.%n", shortfall, packageName);
        }

        input.close();
    }
}
