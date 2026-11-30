
package LC_Q11_ContainerWithMostWater;

import java.util.Scanner;

public class ContainerWithMostWater {

    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int maxWater = 0;

        while (left < right) {
            int width = right - left;
            int h = Math.min(height[left], height[right]);

            int area = width * h;
            maxWater = Math.max(maxWater, area);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxWater;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] height = new int[n];

        System.out.println("Enter the heights:");

        for (int i = 0; i < n; i++) {
            height[i] = sc.nextInt();
        }

        ContainerWithMostWater obj = new ContainerWithMostWater();

        int result = obj.maxArea(height);

        System.out.println("Maximum Water Container Area: " + result);

        sc.close();
    }
}
