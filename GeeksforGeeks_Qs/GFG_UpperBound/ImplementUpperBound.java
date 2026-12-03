package GFG_UpperBound;

import java.util.Scanner;

public class ImplementUpperBound {

    static int upperBound(int[] arr, int target) {

        int n = arr.length;
        int start = 0;
        int end = n - 1;

        int ans = n;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (arr[mid] <= target) {

                // Move to the right side
                start = mid + 1;

            } else {

                // Store the possible answer
                ans = mid;

                // Move to the left side
                end = mid - 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take array size
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        // Take array elements
        int[] arr = new int[n];

        System.out.println("Enter array elements in sorted order:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Take target
        System.out.print("Enter target: ");
        int target = sc.nextInt();

        // Call upperBound method
        int result = upperBound(arr, target);

        System.out.println("Upper Bound Index: " + result);

        sc.close();
    }
}
