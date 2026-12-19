package LC_Q231_PowerOfTwo;

import java.util.Scanner;

public class PowerOfTwo {

    public static boolean isPowerOfTwo(int n) {
        if (n <= 0) {
            return false;
        }

        return (n & (n - 1)) == 0;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (isPowerOfTwo(n)) {
            System.out.println(n + " is a Power of Two");
        } else {
            System.out.println(n + " is not a Power of Two");
        }

        sc.close();
    }
}
