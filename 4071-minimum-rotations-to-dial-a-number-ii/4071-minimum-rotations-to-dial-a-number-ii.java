class Solution {
    public int minRotations(int n, String s) {

        int total = 0;
        int current = 0;

        // Calculate original rotations
        for (int i = 0; i < n; i++) {
            int target = s.charAt(i) - '0';

            total += Math.min(
                Math.abs(target - current),
                10 - Math.abs(target - current)
            );

            current = target;
        }

        int ans = total;

        // Try reversing every possible suffix
        for (int k = 0; k < n; k++) {

            int before = (k == 0) ? 0 : s.charAt(k - 1) - '0';
            int oldDigit = s.charAt(k) - '0';
            int lastDigit = s.charAt(n - 1) - '0';

            int oldCost = Math.abs(before - oldDigit);
            oldCost = Math.min(oldCost, 10 - oldCost);

            int newCost = Math.abs(before - lastDigit);
            newCost = Math.min(newCost, 10 - newCost);

            int candidate = total - oldCost + newCost;

            ans = Math.min(ans, candidate);
        }

        return ans;
    }
}