import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] P = new long[n + 1];
        long[] C = new long[n + 1];

        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[n] = 0;

        for (int l = n - 1; l >= 0; l--) {
            long suffixCostPenalty = (long) k * (C[n] - C[l]);
            for (int r = l; r < n; r++) {
                long subarrayCost = P[r + 1] * (C[r + 1] - C[l]);
                dp[l] = Math.min(dp[l], subarrayCost + suffixCostPenalty + dp[r + 1]);
            }
        }

        return dp[0];
    }
}