class Solution {

    Boolean[][][] memo;

    public boolean hasValidPath(char[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        // A valid parentheses string must have even length
        if ((m + n - 1) % 2 != 0) {
            return false;
        }

        // First character must be '('
        if (grid[0][0] == ')') {
            return false;
        }

        memo = new Boolean[m][n][m + n];

        return dfs(grid, 0, 0, 0);
    }

    private boolean dfs(char[][] grid, int row, int col, int balance) {

        // Add current character
        if (grid[row][col] == '(') {
            balance++;
        } else {
            balance--;
        }

        // Invalid path
        if (balance < 0) {
            return false;
        }

        // Reached the last cell
        if (row == grid.length - 1 &&
            col == grid[0].length - 1) {

            return balance == 0;
        }

        // Already calculated
        if (memo[row][col][balance] != null) {
            return memo[row][col][balance];
        }

        // Move down
        boolean down = false;

        if (row + 1 < grid.length) {
            down = dfs(grid, row + 1, col, balance);
        }

        // Move right
        boolean right = false;

        if (col + 1 < grid[0].length) {
            right = dfs(grid, row, col + 1, balance);
        }

        return memo[row][col][balance] = down || right;
    }
}