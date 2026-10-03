import java.util.*;

class Solution {
    public String[] reorderLogFiles(String[] logs) {

        List<String> letters = new ArrayList<>();
        List<String> digits = new ArrayList<>();

        // Separate letter-logs and digit-logs
        for (String log : logs) {

            String[] parts = log.split(" ");

            // Check first character after identifier
            if (Character.isDigit(parts[1].charAt(0))) {
                digits.add(log);
            } else {
                letters.add(log);
            }
        }

        // Sort letter-logs
        Collections.sort(letters, (a, b) -> {

            String[] x = a.split(" ", 2);
            String[] y = b.split(" ", 2);

            // Compare contents first
            int result = x[1].compareTo(y[1]);

            // If contents are same, compare identifiers
            if (result == 0) {
                return x[0].compareTo(y[0]);
            }

            return result;
        });

        // Put letters first, then digits
        letters.addAll(digits);

        return letters.toArray(new String[0]);
    }
}