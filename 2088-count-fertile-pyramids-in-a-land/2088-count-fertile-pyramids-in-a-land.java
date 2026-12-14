class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid, true) + count(grid, false);
    }

    private int count(int[][] grid, boolean upright) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        int total = 0;

        for (int idx = 0; idx < m; idx++) {
            int i = upright ? (m - 1 - idx) : idx;
            int nextRow = upright ? (i + 1) : (i - 1);

            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    continue;
                }
                if (nextRow < 0 || nextRow >= m || j == 0 || j == n - 1) {
                    dp[i][j] = 1;
                } else {
                    int minChild = Math.min(
                        dp[nextRow][j - 1],
                        Math.min(dp[nextRow][j], dp[nextRow][j + 1])
                    );
                    dp[i][j] = 1 + minChild;
                    total += dp[i][j] - 1;
                }
            }
        }

        return total;
    }
}
