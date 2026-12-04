package LC_Q3884_FirstMatchingCharacter;

import java.util.Scanner;

public class FirstMatchingCharacterFromBothEnds {

    public int firstMatchingIndex(String s) {
        int n = s.length();

        for (int i = 0; i < n; i++) {
            int j = n - i - 1;

            if (s.charAt(i) == s.charAt(j)) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        FirstMatchingCharacterFromBothEnds obj =
                new FirstMatchingCharacterFromBothEnds();

        int result = obj.firstMatchingIndex(s);

        System.out.println("First Matching Index: " + result);

        sc.close();
    }
}
