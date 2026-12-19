// Qn.3(b) - Primitive and reference variables: total cost and Stack vs. Heap allocation

public class MemoryAllocationDemo {

    public static void main(String[] args) {
        int qty = 4;
        double unitPrice = 12500.50;
        boolean isTaxable = true;
        String item = "Router";

        double subtotal = qty * unitPrice;                    // 4 * 12500.50 = 50002.00
        double vat = isTaxable ? subtotal * 0.18 : 0.0;       // 18% VAT if taxable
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

/*
 * STACK vs. HEAP MEMORY ALLOCATION (while main() is running)
 *
 *   STACK  (frame for main)                  HEAP
 *  +-------------------------------+        +-------------------------------------+
 *  | args      | ref  ------------------->  | String[] object (length 0)          |
 *  | qty       | int     4         |        |                                     |
 *  | unitPrice | double  12500.50  |        |  String Constant Pool               |
 *  | isTaxable | boolean true      |        |  +-------------------------------+  |
 *  | item      | ref  ------------------->  |  | String object "Router"        |  |
 *  | subtotal  | double  50002.0   |        |  +-------------------------------+  |
 *  | vat       | double  9000.36   |        |                                     |
 *  | totalCost | double  59002.36  |        |                                     |
 *  +-------------------------------+        +-------------------------------------+
 *
 * - Primitives (int, double, boolean) are local variables, so their VALUES are stored
 *   directly in main()'s stack frame.
 * - item is a reference variable: the stack holds only the reference (address); the actual
 *   String object "Router" lives on the heap (in the String constant pool, since it is a literal).
 * - When main() returns, its stack frame is popped; the String object becomes eligible for
 *   garbage collection once no references point to it.
 */
