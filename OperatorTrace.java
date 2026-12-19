public class OperatorTrace {

    public static void main(String[] args) {
        int a = 12, b = 5, c = 2;
        int res1 = a / b + a % b * c;
        int res2 = ++a - b-- + (c *= 3);
        String status = (res1 > 10 && b == 4) ? "APPROVED" : "HOLD";
        System.out.println(a + " | " + b + " | " + c + " | " + res1 + " | " + res2 + " | " + status);
    }
}
