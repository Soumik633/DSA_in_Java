package LC_Q709_ToLowerCase;

import java.util.Scanner;

public class ToLowerCase {

    public String toLowerCase(String s) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                ch = (char) (ch + 32);
            }

            result.append(ch);
        }

        return result.toString();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        ToLowerCase obj = new ToLowerCase();

        String result = obj.toLowerCase(s);

        System.out.println("Lowercase String: " + result);

        sc.close();
    }
}
