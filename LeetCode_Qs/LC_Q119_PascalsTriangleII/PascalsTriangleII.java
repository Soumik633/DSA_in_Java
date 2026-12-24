package LC_Q119_PascalsTriangleII;

import java.util.*;

public class PascalsTriangleII {

    public List<Integer> getRow(int rowIndex) {
        List<Integer> ans = new ArrayList<>();

        ans.add(1);

        for (int i = 1; i <= rowIndex; i++) {
            for (int j = i - 1; j > 0; j--) {
                ans.set(j, ans.get(j) + ans.get(j - 1));
            }
            ans.add(1);
        }

        return ans;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter row index: ");
        int rowIndex = sc.nextInt();

        PascalsTriangleII obj = new PascalsTriangleII();

        List<Integer> result = obj.getRow(rowIndex);

        System.out.println("Pascal's Triangle Row: " + result);

        sc.close();
    }
}
