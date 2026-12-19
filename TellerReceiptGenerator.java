// Qn.3(d) - Teller receipt generator
// Reads customer and item details, computes Subtotal, 18% VAT and Grand Total,
// then prints an aligned receipt using printf with \n and \t escape sequences.

import java.util.Scanner;

public class TellerReceiptGenerator {

    private static final double VAT_RATE = 0.18;   // 18% VAT

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // (i) Prompt for and read the customer's details
        System.out.print("Enter customer full name : ");
        String customerName = input.nextLine();

        System.out.print("Enter item description   : ");
        String itemDescription = input.nextLine();

        System.out.print("Enter unit price (UGX)   : ");
        double unitPrice = input.nextDouble();

        System.out.print("Enter quantity           : ");
        int quantity = input.nextInt();

        // (ii) Compute Subtotal, VAT and Grand Total
        double subtotal   = unitPrice * quantity;
        double vat        = subtotal * VAT_RATE;
        double grandTotal = subtotal + vat;

        // (iii) Print a neatly aligned receipt (two decimal places, UGX labels)
        System.out.printf("%n==============================================%n");
        System.out.printf("\t   KAMPALA FINTECH TELLER RECEIPT\n");
        System.out.printf("==============================================\n");
        System.out.printf("Customer\t: %s\n", customerName);
        System.out.printf("Item\t\t: %s\n", itemDescription);
        System.out.printf("Unit Price\t: UGX %,15.2f\n", unitPrice);
        System.out.printf("Quantity\t: %19d\n", quantity);
        System.out.printf("----------------------------------------------\n");
        System.out.printf("Subtotal\t: UGX %,15.2f\n", subtotal);
        System.out.printf("VAT (18%%)\t: UGX %,15.2f\n", vat);
        System.out.printf("----------------------------------------------\n");
        System.out.printf("GRAND TOTAL\t: UGX %,15.2f\n", grandTotal);
        System.out.printf("==============================================\n");
        System.out.printf("\tThank you for banking with us!\n");

        input.close();
    }
}
