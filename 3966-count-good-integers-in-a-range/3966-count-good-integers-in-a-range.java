class Solution {
    public long goodIntegers(long l, long r, int k) {
        return solve(r, k) - solve(l - 1, k);
    }

    private long solve(long num, int k) {
        if (num <= 0) return 0;

        char[] digits = String.valueOf(num).toCharArray();
        long[][] memo = new long[digits.length][11];

        for (long[] row : memo) {
            Arrays.fill(row, -1);
        }

        return dfs(0, -1, true, digits, k, memo);
    }

    private long dfs(int pos, int prev, boolean tight, char[] digits,
                     int k, long[][] memo) {
        if (pos == digits.length) {
            return prev == -1 ? 0 : 1;
        }

        if (!tight && memo[pos][prev + 1] != -1) {
            return memo[pos][prev + 1];
        }

        int limit = tight ? digits[pos] - '0' : 9;
        long ans = 0;

        for (int d = 0; d <= limit; d++) {
            if (prev == -1 && d == 0) {
                ans += dfs(pos + 1, -1, tight && d == limit,
                           digits, k, memo);
            } else if (prev == -1 || Math.abs(d - prev) <= k) {
                ans += dfs(pos + 1, d, tight && d == limit,
                           digits, k, memo);
            }
        }

        if (!tight) {
            memo[pos][prev + 1] = ans;
        }

        return ans;
    }
}