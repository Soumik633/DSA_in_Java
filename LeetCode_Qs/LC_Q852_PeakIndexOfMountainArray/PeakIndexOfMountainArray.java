package LC_Q852_PeakIndexOfMountainArray;

import java.util.Scanner;

public class PeakIndexOfMountainArray {

    public int peakIndexInMountainArray(int[] arr) {
        int n = arr.length;
        int start = 0;
        int end = n - 1;
        int ans = n;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] >= arr[mid + 1]) {
                ans = mid;
                // Move left
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        PeakIndexOfMountainArray obj = new PeakIndexOfMountainArray();

        int result = obj.peakIndexInMountainArray(arr);

        System.out.println("Peak Index: " + result);
        
        sc.close();
    }
}
