class Solution {
    public long maxAlternatingSum(int[] nums) {

        long NEG = Long.MIN_VALUE / 4;

        // dp[0][0] = no deletion, next sign is +
        // dp[0][1] = no deletion, next sign is -
        // dp[1][0] = one deletion, next sign is +
        // dp[1][1] = one deletion, next sign is -
        long[][] dp = {
            {NEG, NEG},
            {NEG, NEG}
        };

        long answer = NEG;

        for (int x : nums) {

            long[][] next = {
                {NEG, NEG},
                {NEG, NEG}
            };

            // Start a new subarray with x
            next[0][1] = x;

            for (int deleted = 0; deleted <= 1; deleted++) {

                for (int sign = 0; sign <= 1; sign++) {

                    if (dp[deleted][sign] == NEG) {
                        continue;
                    }

                    long value = dp[deleted][sign];

                    // Take the current number
                    if (sign == 0) {
                        next[deleted][1] =
                            Math.max(next[deleted][1], value + x);
                    } else {
                        next[deleted][0] =
                            Math.max(next[deleted][0], value - x);
                    }

                    // Delete the current number
                    if (deleted == 0) {
                        next[1][sign] =
                            Math.max(next[1][sign], value);
                    }
                }
            }

            dp = next;

            answer = Math.max(answer, dp[0][0]);
            answer = Math.max(answer, dp[0][1]);
            answer = Math.max(answer, dp[1][0]);
            answer = Math.max(answer, dp[1][1]);
        }

        return answer;
    }
}