package GFG_CountOccurrences;

import java.util.Scanner;

public class CountOccurrencesInSortedArray {

    static int countFreq(int[] arr, int target) {

        int lbIndex = getLowerBound(arr, target);
        int ubIndex = getUpperBound(arr, target);

        int ans = ubIndex - lbIndex;

        return ans;
    }

    static int getLowerBound(int arr[], int target) {

        int n = arr.length;
        int start = 0;
        int end = n - 1;
        int ans = n;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (arr[mid] >= target) {
                ans = mid;
                end = mid - 1;
            } 
            else {
                start = mid + 1;
            }
        }

        return ans;
    }

    static int getUpperBound(int arr[], int target) {

        int n = arr.length;
        int start = 0;
        int end = n - 1;
        int ans = n;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (arr[mid] <= target) {
                start = mid + 1;
            } 
            else {
                ans = mid;
                end = mid - 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter " + n + " sorted array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target element: ");
        int target = sc.nextInt();

        int result = countFreq(arr, target);

        System.out.println("Frequency of " + target + " = " + result);

        sc.close();
    }
}
