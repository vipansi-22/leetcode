import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] e : edges) {
            prereq[e[1]] |= 1 << e[0];
        }

        int size = 1 << n;
        long[] dp = new long[size];
        Arrays.fill(dp, Long.MIN_VALUE / 4);
        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] == Long.MIN_VALUE / 4) {
                continue;
            }
            int pos = Integer.bitCount(mask) + 1;
            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) == 0 && (mask & prereq[v]) == prereq[v]) {
                    int nextMask = mask | (1 << v);
                    long candidate = dp[mask] + (long) score[v] * pos;
                    if (candidate > dp[nextMask]) {
                        dp[nextMask] = candidate;
                    }
                }
            }
        }

        return (int) dp[size - 1];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna