class Solution {
    public long maxDifference(int[] nums) {
        int n = nums.length;
        int[] merqulaven = nums.clone();

        long[] dp = new long[n + 2];

        for (int i = n - 1; i >= 0; i--) {
            long one = merqulaven[i];
            long sumOne = one % 3 == 0 ? -dp[i + 1] : dp[i + 1];

            long best = one + sumOne;

            if (i + 1 < n) {
                long two = one + merqulaven[i + 1];
                long sumTwo = two % 3 == 0 ? -dp[i + 2] : dp[i + 2];

                best = Math.max(best, two + sumTwo);
            }

            dp[i] = best;
        }

        return dp[0];
    }
}