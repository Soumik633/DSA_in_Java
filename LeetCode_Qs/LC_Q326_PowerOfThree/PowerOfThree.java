package LC_Q326_PowerOfThree;

import java.util.Scanner;

public class PowerOfThree {

    public boolean isPowerOfThree(int n) {

        if (n <= 0) {
            return false;
        }

        // Step-1. If n is less than or equal to 0, return false.
        // Step-2. Keep dividing n by 3 while it is divisible by 3.
        // Step-3. After division:
        // If n == 1, return true.
        // Else, return false.

        while (n % 3 == 0) {
            n = n / 3;
        }

        return n == 1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        PowerOfThree obj = new PowerOfThree();

        boolean result = obj.isPowerOfThree(n);

        if (result) {
            System.out.println(n + " is a Power of Three.");
        } else {
            System.out.println(n + " is not a Power of Three.");
        }

        sc.close();
    }
}