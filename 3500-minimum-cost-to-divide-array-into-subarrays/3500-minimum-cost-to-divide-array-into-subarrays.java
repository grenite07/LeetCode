class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNum = new long[n + 1];
        long[] prefixCost = new long[n + 1];
        long[] suffixCost = new long[n + 1];

        // Calculate prefix sums
        for (int i = 0; i < n; i++) {
            prefixNum[i + 1] = prefixNum[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        // Calculate suffix sums
        for (int i = n - 1; i >= 0; i--) {
            suffixCost[i] = suffixCost[i + 1] + cost[i];
        }

        // DP
        long[] dp = new long[n + 1];

        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            dp[i] = Long.MAX_VALUE;

            for (int j = 0; j < i; j++) {

                long currentCost =
                    prefixNum[i] *
                    (prefixCost[i] - prefixCost[j]);

                // Additional cost for making a cut
                if (j > 0) {
                    currentCost += (long) k * suffixCost[j];
                }

                dp[i] = Math.min(
                    dp[i],
                    dp[j] + currentCost
                );
            }
        }

        return dp[n] + (long) k * prefixCost[n];
    }
}
