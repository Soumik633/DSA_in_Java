package LC_Q301_RemoveInvalidParentheses;

import java.util.*;

public class RemoveInvalidParentheses {

    public List<String> removeInvalidParentheses(String s) {

        List<String> result = new ArrayList<>();
        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.add(s);
        visited.add(s);

        boolean found = false;

        while (!queue.isEmpty()) {

            String str = queue.poll();

            if (isValid(str)) {
                result.add(str);
                found = true;
            }

            if (found) {
                continue;
            }

            for (int i = 0; i < str.length(); i++) {

                if (str.charAt(i) != '(' && str.charAt(i) != ')') {
                    continue;
                }

                String next = str.substring(0, i) + str.substring(i + 1);

                if (!visited.contains(next)) {
                    queue.add(next);
                    visited.add(next);
                }
            }
        }

        return result;
    }

    private boolean isValid(String s) {

        int count = 0;

        for (char c : s.toCharArray()) {

            if (c == '(') {
                count++;
            }
            else if (c == ')') {
                count--;

                if (count < 0) {
                    return false;
                }
            }
        }

        return count == 0;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        RemoveInvalidParentheses obj = new RemoveInvalidParentheses();

        List<String> result = obj.removeInvalidParentheses(s);

        System.out.println("Valid strings after removing minimum parentheses:");

        for (String str : result) {
            System.out.println(str);
        }

        sc.close();
    }
}

