class Solution {
    public int minCostClimbingStairs(int[] cost) {

        int[] dp = new int[cost.length];
        Arrays.fill(dp, -1);
        return Math.min(solve(cost, 0,dp), solve(cost, 1,dp));
    }

    public int solve(int[] cost, int i,int[] dp) {
        if (i >= cost.length)
            return 0;
        if (dp[i] != -1) return dp[i];
        int step1 = cost[i] + solve(cost, i + 1,dp);
        int step2 = cost[i] + solve(cost, i + 2,dp);
        return dp[i]=Math.min(step1, step2);
    }
}