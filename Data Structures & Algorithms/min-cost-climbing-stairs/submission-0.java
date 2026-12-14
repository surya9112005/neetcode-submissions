class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        return Math.min(f(0, cost, dp), f(1, cost, dp));
    }

    public int f(int i, int[] cost, int[] dp) {

        if(i >= cost.length) return 0;

        if(dp[i] != -1) return dp[i];

        int one = cost[i] + f(i+1, cost, dp);
        int two = cost[i] + f(i+2, cost, dp);

        return dp[i] = Math.min(one, two);
    }
}