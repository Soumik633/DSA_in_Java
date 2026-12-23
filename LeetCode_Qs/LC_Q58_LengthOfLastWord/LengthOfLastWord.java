package LC_Q58_LengthOfLastWord;

import java.util.Scanner;

public class LengthOfLastWord {

    public int lengthOfLastWord(String s) {
        int i = s.length() - 1;
        int count = 0;

        // Skip trailing spaces
        while (i >= 0 && s.charAt(i) == ' ') {
            i--;
        }

        // Count last word characters
        while (i >= 0 && s.charAt(i) != ' ') {
            count++;
            i--;
        }

        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        LengthOfLastWord obj = new LengthOfLastWord();

        int result = obj.lengthOfLastWord(s);

        System.out.println("Length of last word: " + result);

        sc.close();
    }
}
