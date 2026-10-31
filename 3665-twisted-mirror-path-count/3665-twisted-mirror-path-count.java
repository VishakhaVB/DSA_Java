
class Solution {
    private static final int MOD = 1_000_000_007;

    public int uniquePaths(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        long[][] dp = new long[m][n];

        dp[0][0] = 1;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (dp[i][j] == 0) {
                    continue;
                }

                // Try moving right.
                move(grid, dp, i, j + 1, 0, dp[i][j]);

                // Try moving down.
                move(grid, dp, i + 1, j, 1, dp[i][j]);
            }
        }

        return (int) dp[m - 1][n - 1];
    }

    // direction: 0 = right, 1 = down
    private void move(int[][] grid, long[][] dp,
                      int r, int c, int direction, long ways) {

        int m = grid.length;
        int n = grid[0].length;

        while (r >= 0 && r < m && c >= 0 && c < n) {

            if (grid[r][c] == 0) {
                dp[r][c] = (dp[r][c] + ways) % MOD;
                return;
            }

            // Mirror redirects right to down,
            // and down to right.
            if (direction == 0) {
                r++;
                direction = 1;
            } else {
                c++;
                direction = 0;
            }
        }
    }
}
