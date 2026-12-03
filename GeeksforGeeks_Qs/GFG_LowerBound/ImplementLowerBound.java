package GFG_LowerBound;

import java.util.Scanner;

public class ImplementLowerBound {

    static int lowerBound(int[] arr, int target) {

        int n = arr.length;
        int start = 0;
        int end = n - 1;

        int ans = n;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (target <= arr[mid]) {
                ans = mid;
                end = mid - 1;
            } 
            else {
                start = mid + 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input array size
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Input array elements
        System.out.println("Enter array elements in sorted order:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Input target
        System.out.print("Enter target: ");
        int target = sc.nextInt();

        // Find lower bound
        int result = lowerBound(arr, target);

        System.out.println("Lower Bound Index: " + result);

        sc.close();
    }
}
