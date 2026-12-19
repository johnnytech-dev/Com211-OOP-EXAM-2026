// Qn.5(b) - Hand-trace verification of the operator expressions
//
// Start: a = 12, b = 5, c = 2
//
// res1 = a / b + a % b * c
//      = 12 / 5 + 12 % 5 * 2      (/, %, * have higher precedence than +, evaluated left to right)
//      = 2 + 2 * 2                (integer division: 12 / 5 = 2; remainder 12 % 5 = 2)
//      = 2 + 4
//      = 6
//
// res2 = ++a - b-- + (c *= 3)
//      ++a      -> a becomes 13, value used = 13   (pre-increment)
//      b--      -> value used = 5, then b becomes 4 (post-decrement)
//      (c *= 3) -> c = 2 * 3 = 6, value used = 6
//      = 13 - 5 + 6
//      = 14
//
// status = (res1 > 10 && b == 4) ? "APPROVED" : "HOLD"
//      res1 > 10 -> 6 > 10 -> false, so && short-circuits (b == 4 is not evaluated)
//      status = "HOLD"
//
// Final values: a = 13, b = 4, c = 6, res1 = 6, res2 = 14, status = "HOLD"
// Printed line: 13 | 4 | 6 | 6 | 14 | HOLD

public class OperatorTrace {

    public static void main(String[] args) {
        int a = 12, b = 5, c = 2;
        int res1 = a / b + a % b * c;
        int res2 = ++a - b-- + (c *= 3);
        String status = (res1 > 10 && b == 4) ? "APPROVED" : "HOLD";
        System.out.println(a + " | " + b + " | " + c + " | " + res1 + " | " + res2 + " | " + status);
    }
}
