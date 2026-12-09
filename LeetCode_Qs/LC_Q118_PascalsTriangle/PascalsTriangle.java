package LC_Q118_PascalsTriangle;

import java.util.*;

public class PascalsTriangle {

    public List<List<Integer>> generate(int numRows) {

        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {

            List<Integer> row = new ArrayList<>();

            for (int j = 0; j <= i; j++) {

                long res = 1;

                for (int k = 0; k < j; k++) {
                    res = res * (i - k) / (k + 1);
                }

                row.add((int) res) ;
            }

            ans.add(row);
        }

        return ans;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int numRows = sc.nextInt();

        PascalsTriangle obj = new PascalsTriangle();

        List<List<Integer>> result = obj.generate(numRows);

        System.out.println("Pascal's Triangle:");

        for (List<Integer> row : result) {
            System.out.println(row);
        }

        sc.close();
    }
}