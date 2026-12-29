class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            prereq[v] |= (1 << u);
        }

        int totalStates = 1 << n;
        long[] dp = new long[totalStates];
        Arrays.fill(dp, -1L);
        dp[0] = 0L;

        for (int mask = 0; mask < totalStates; mask++) {
            if (dp[mask] == -1L) {
                continue;
            }

            int pos = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {
                // Skip if node v is already in mask
                if ((mask & (1 << v)) != 0) {
                    continue;
                }

                // Check if all prerequisites of v are already placed in mask
                if ((mask & prereq[v]) == prereq[v]) {
                    int nextMask = mask | (1 << v);
                    long nextProfit = dp[mask] + (long) score[v] * pos;
                    if (nextProfit > dp[nextMask]) {
                        dp[nextMask] = nextProfit;
                    }
                }
            }
        }

        return (int) dp[totalStates - 1];
    }
}