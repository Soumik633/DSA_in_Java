package LC_Q812_LargestTriangleArea;

import java.util.Scanner;

public class LargestTriangleArea {

    public double largestTriangleArea(int[][] points) {

        double maxArea = 0;
        int n = points.length;

        for (int i = 0; i < n - 2; i++) {
            for (int j = i + 1; j < n - 1; j++) {
                for (int k = j + 1; k < n; k++) {

                    double area = Math.abs(
                        (points[i][0] - points[k][0]) *
                        (points[j][1] - points[i][1]) -
                        (points[j][0] - points[i][0]) *
                        (points[k][1] - points[i][1])
                    ) / 2.0;

                    maxArea = Math.max(maxArea, area);
                }
            }
        }

        return maxArea;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of points: ");
        int n = sc.nextInt();

        int[][] points = new int[n][2];

        System.out.println("Enter x and y coordinates:");

        for (int i = 0; i < n; i++) {
            System.out.print("Point " + (i + 1) + ": ");
            points[i][0] = sc.nextInt();
            points[i][1] = sc.nextInt();
        }

        LargestTriangleArea obj = new LargestTriangleArea();

        double result = obj.largestTriangleArea(points);

        System.out.println("Largest Triangle Area: " + result);

        sc.close();
    }
}

