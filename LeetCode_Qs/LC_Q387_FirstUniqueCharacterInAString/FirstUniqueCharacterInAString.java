package LC_Q387_FirstUniqueCharacterInAString;

import java.util.Scanner;

public class FirstUniqueCharacterInAString {

    public int firstUniqChar(String s) {

        int[] freq = new int[26];

        // Step 1: Count frequency of each character
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // Step 2: Find the first unique character
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }

        // Step 3: No unique character found
        return -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        FirstUniqueCharacterInAString obj = new FirstUniqueCharacterInAString();

        int result = obj.firstUniqChar(s);

        System.out.println("Index of first unique character: " + result);

        sc.close();
    }
}
