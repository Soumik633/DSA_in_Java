package LC_Q29_DivideTwoIntegers;

import java.util.Scanner;

public class DivideTwoIntegers {

    public int divide(int dividend, int divisor) {

        // Handle overflow case
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        // Convert to long to avoid overflow
        long a = Math.abs((long) dividend);
        long b = Math.abs((long) divisor);

        // Check result sign
        boolean negative = (dividend < 0) ^ (divisor < 0);

        long ans = 0;

        while (a >= b) {
            long temp = b;
            long multiple = 1;

            // Find the largest multiple using bit shifting
            while (a >= (temp << 1)) {
                temp <<= 1;
                multiple <<= 1;
            }

            a -= temp;
            ans += multiple;
        }

        return negative ? (int) -ans : (int) ans;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter dividend: ");
        int dividend = sc.nextInt();

        System.out.print("Enter divisor: ");
        int divisor = sc.nextInt();

        if (divisor == 0) {
            System.out.println("Division by zero is not allowed.");
        } else {
            DivideTwoIntegers obj = new DivideTwoIntegers();

            int result = obj.divide(dividend, divisor);

            System.out.println("Result: " + result);
        }

        sc.close();
    }
}
