package LC_Q896_MonotonicArray;

import java.util.Scanner;

public class MonotonicArray {

    public boolean isMonotonic(int[] nums) {

        boolean increasing = true;
        boolean decreasing = true;

        for (int i = 1; i < nums.length; i++) {

            if (nums[i] > nums[i - 1]) {
                decreasing = false;
            }

            if (nums[i] < nums[i - 1]) {
                increasing = false;
            }
        }

        return increasing || decreasing;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        MonotonicArray obj = new MonotonicArray();

        boolean result = obj.isMonotonic(nums);

        if (result) {
            System.out.println("The array is Monotonic.");
        } else {
            System.out.println("The array is not Monotonic.");
        }

        sc.close();
    }
}
