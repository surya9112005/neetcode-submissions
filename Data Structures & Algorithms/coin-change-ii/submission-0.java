class Solution {
    public int change(int amount, int[] coins) {
        int n=coins.length;
        int[][]dp=new int[n][amount+1];
        for(int[]row:dp){
            Arrays.fill(row,-1);
        }
     int ans=f(coins,dp,0,n,amount);
     if(ans==(int)1e9)return 0;
     return ans;
    }
    public int f(int[]coins,int[][]dp,int i,int n,int amount){
        int INF=(int)1e9;
        if(amount==0)return 1;
        if(i==n){
            return 0;
        }
        if(dp[i][amount]!=-1)return dp[i][amount];
         int notpick=f(coins,dp,i+1,n,amount);
         int pick=0;
         if(amount>=coins[i]){
            pick=f(coins,dp,i,n,amount-coins[i]);
         }
         return dp[i][amount]=pick+notpick;
    }
}
