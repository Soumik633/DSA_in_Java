package LC_Q28_FindIndexOfFirstOccurrenceInString;

import java.util.Scanner;

public class FindIndexOfFirstOccurrenceInString {

    public int strStr(String haystack, String needle) {

        int n = haystack.length();
        int m = needle.length();

        for (int i = 0; i <= n - m; i++) {

            int j = 0; // For pointing the needle string

            while (j < m && haystack.charAt(i + j) == needle.charAt(j)) {
                j++;
            }

            if (j == m) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Haystack: ");
        String haystack = sc.nextLine();

        System.out.print("Enter Needle: ");
        String needle = sc.nextLine();

        FindIndexOfFirstOccurrenceInString obj =
                new FindIndexOfFirstOccurrenceInString();

        int result = obj.strStr(haystack, needle);

        System.out.println("First occurrence index: " + result);

        sc.close();
    }
}
