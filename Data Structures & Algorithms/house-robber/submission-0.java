class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        int[]dp=new int[n+1];
        Arrays.fill(dp,-1);
        return f(nums,n,dp);  
    }
    public int f(int[]nums,int n,int[]dp){
        if(0>=n)return 0;
        if(dp[n]!=-1)return dp[n];
        int pick=nums[n-1]+f(nums,n-2,dp);
        int notpick=f(nums,n-1,dp);
         return dp[n]=Math.max(pick,notpick);
    }
}
