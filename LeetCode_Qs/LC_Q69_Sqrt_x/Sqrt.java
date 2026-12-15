package LC_Q69_Sqrt_x;

import java.util.Scanner;

public class Sqrt {

    public int mySqrt(int x) {
        if (x < 2) {
            return x;
        }

        int s = 1;
        int e = x / 2;
        int ans = 0;

        while (s <= e) {
            int mid = s + (e - s) / 2;

            if (mid <= x / mid) {
                ans = mid;
                s = mid + 1;
            } else {
                e = mid - 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int x = sc.nextInt();

        Sqrt obj = new Sqrt();

        int result = obj.mySqrt(x);

        System.out.println("Square Root: " + result);

        sc.close();
    }
}
