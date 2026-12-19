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

    public static void main(String[] args) {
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
