import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereqMask = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereqMask[v] |= (1 << u);
        }

        int fullMask = 1 << n;
        int[] dp = new int[fullMask];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < fullMask; mask++) {
            if (dp[mask] == -1) {
                continue;
            }
            int position = Integer.bitCount(mask) + 1;

            for (int node = 0; node < n; node++) {
                boolean alreadyPlaced = ((mask >> node) & 1) == 1;
                boolean depsSatisfied = (mask & prereqMask[node]) == prereqMask[node];
                if (alreadyPlaced || !depsSatisfied) {
                    continue;
                }

                int nextMask = mask | (1 << node);
                int candidate = dp[mask] + position * score[node];
                if (candidate > dp[nextMask]) {
                    dp[nextMask] = candidate;
                }
            }
        }

        return dp[fullMask - 1];
    }
}
