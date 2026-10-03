class Solution {
    int[][] dp;
    int[] suffix;

    public int stoneGameII(int[] piles) {
        int n = piles.length;

        dp = new int[n][n + 1];
        suffix = new int[n + 1];

        // Build suffix sum
        for (int i = n - 1; i >= 0; i--) {
            suffix[i] = piles[i] + suffix[i + 1];
        }

        return solve(0, 1, piles);
    }

    private int solve(int i, int M, int[] piles) {

        // All remaining piles can be taken
        if (i >= piles.length) {
            return 0;
        }

        // If we can take all remaining piles
        if (2 * M >= piles.length - i) {
            return suffix[i];
        }

        if (dp[i][M] != 0) {
            return dp[i][M];
        }

        int best = 0;

        // Try taking X piles
        for (int X = 1; X <= 2 * M && i + X <= piles.length; X++) {

            int newM = Math.max(M, X);

            // Current player's stones
            int current = suffix[i] - solve(i + X, newM, piles);

            best = Math.max(best, current);
        }

        dp[i][M] = best;

        return best;
    }
}