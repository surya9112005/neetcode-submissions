class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1)return nums[0];
        int[]dp=new int[n+1];
        int[]dp1=new int[n+1];
        Arrays.fill(dp,-1);
        Arrays.fill(dp1,-1);
        int odd=f(0,n-2,nums,dp);
        int even=f(1,n-1,nums,dp1);
        return Math.max(odd,even);
    }
    public static int f(int i,int n,int[]nums,int[]dp){
        if(i>n)return 0;
        if(dp[n]!=-1)return dp[n];
        int pick=nums[n]+f(i,n-2,nums,dp);
        int notpick=f(i,n-1,nums,dp);
       return dp[n]=Math.max(pick,notpick);
    }
}
