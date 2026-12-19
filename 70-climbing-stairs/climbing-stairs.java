class Solution {
    public int helper(int i, int n, int[] dp){
        if(dp[i]!= -1)return dp[i];
        if(i>n)return dp[i] =  0;
        if(i == n)return dp[i] = 1;
        int ans = 0;
        ans += helper(i+1,n,dp);
        ans += helper(i+2,n,dp);
        return dp[i] = ans;
    }
    public int climbStairs(int n) {
        int[]dp = new int[n+2];
        Arrays.fill(dp,-1);
        return helper(0,n,dp);
    }
}