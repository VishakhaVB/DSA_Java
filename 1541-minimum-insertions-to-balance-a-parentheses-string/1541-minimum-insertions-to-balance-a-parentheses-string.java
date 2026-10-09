class Solution {
    public int minInsertions(String s) {
        int open = 0;
        int count = 0;
        int i = 0;

        while (i < s.length()) {
            if (s.charAt(i) == '(') {
                open++;
                i++;
            } else {
                // We need two consecutive ')'
                if (i + 1 < s.length() && s.charAt(i + 1) == ')') {
                    i += 2;
                } else {
                    count++; // Insert one ')'
                    i++;
                }

                if (open > 0) {
                    open--;
                } else {
                    count++; // Insert one '('
                }
            }
        }

        return count + open * 2;
    }
}