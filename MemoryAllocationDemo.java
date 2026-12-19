public class MemoryAllocationDemo {

    public static void main(String[] args) {
        int qty = 4;
        double unitPrice = 12500.50;
        boolean isTaxable = true;
        String item = "Router";

        double subtotal = qty * unitPrice;
        double vat = isTaxable ? subtotal * 0.18 : 0.0;
        double totalCost = subtotal + vat;

        System.out.println("Item       : " + item);
        System.out.println("Quantity   : " + qty);
        System.out.printf("Unit Price : UGX %,.2f%n", unitPrice);
        System.out.println("Taxable    : " + isTaxable);
        System.out.printf("Subtotal   : UGX %,.2f%n", subtotal);
        System.out.printf("VAT (18%%)  : UGX %,.2f%n", vat);
        System.out.printf("Total Cost : UGX %,.2f%n", totalCost);
    }
}
