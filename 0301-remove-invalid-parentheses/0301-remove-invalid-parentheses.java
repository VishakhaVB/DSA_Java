import java.util.*;

class Solution {

    public List<String> removeInvalidParentheses(String s) {

        List<String> ans = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        queue.add(s);
        visited.add(s);

        boolean found = false;

        while (!queue.isEmpty()) {

            int size = queue.size();

            while (size-- > 0) {

                String current = queue.poll();

                // Check if current string is valid
                if (isValid(current)) {
                    ans.add(current);
                    found = true;
                }

                // If we already found valid strings,
                // don't remove any more parentheses.
                if (found) {
                    continue;
                }

                // Remove one parenthesis at every position
                for (int i = 0; i < current.length(); i++) {

                    if (current.charAt(i) != '(' &&
                        current.charAt(i) != ')') {
                        continue;
                    }

                    String next = current.substring(0, i)
                            + current.substring(i + 1);

                    if (!visited.contains(next)) {
                        visited.add(next);
                        queue.add(next);
                    }
                }
            }

            // We found answers at this level,
            // so minimum removals are achieved.
            if (found) {
                break;
            }
        }

        return ans;
    }

    // Checks whether parentheses are valid
    private boolean isValid(String s) {

        int balance = 0;

        for (char c : s.toCharArray()) {

            if (c == '(') {
                balance++;
            } 
            else if (c == ')') {
                balance--;

                // More ')' than '('
                if (balance < 0) {
                    return false;
                }
            }
        }

        return balance == 0;
    }
}