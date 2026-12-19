// Qn.5(c) - Refactored kiosk validation method
//
// Bugs in the original checkPromo():
//
// 1. Logical bug - wrong order in the if...else if ladder.
//    "score >= 50" is tested first, so any score of 80 or more is caught there and prints
//    "Pass"; the "score >= 80" branch can never run (unreachable "Distinction").
//    Fix: test the stricter condition (>= 80) first, then >= 50.
//
// 2. Logical bug - comparing Strings with ==.
//    "tier == "GOLD"" compares object references, not text. A tier read from input or
//    built at runtime ("GOLD" from Scanner, substring, etc.) is a different object, so the
//    test is false even when the text is GOLD.
//    Fix: use "GOLD".equals(tier) (also safe when tier is null).
//
// 3. Syntax bug - assignment (=) used instead of a comparison.
//    "balance = 5000" assigns 5000 to balance and yields a double, and && cannot be applied
//    to boolean and double, so the code does not compile.
//    Fix: use a relational operator: balance >= 5000.

public class CheckPromo {

    public static void checkPromo(int score, String tier, double balance) {
        if (score >= 80) {
            System.out.println("Distinction");
        } else if (score >= 50) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        if ("GOLD".equals(tier) && balance >= 5000) {
            System.out.println("VIP Discount Unlocked");
        }
    }

    // Test runs
    public static void main(String[] args) {
        // Builds "GOLD" at runtime, like a value read from a USSD menu
        String goldFromInput = new String("GOLD");

        System.out.println("Test 1: checkPromo(85, \"GOLD\", 7500.0)");
        checkPromo(85, goldFromInput, 7500.0);

        System.out.println("\nTest 2: checkPromo(65, \"GOLD\", 3000.0)");
        checkPromo(65, goldFromInput, 3000.0);

        System.out.println("\nTest 3: checkPromo(40, \"SILVER\", 9000.0)");
        checkPromo(40, "SILVER", 9000.0);

        System.out.println("\nTest 4: checkPromo(50, \"GOLD\", 5000.0)");
        checkPromo(50, goldFromInput, 5000.0);
    }
}
