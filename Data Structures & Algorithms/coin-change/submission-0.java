class Solution {
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;
        int[][]dp=new int[n][amount+1];//coz amount chnages 
        for(int[]row:dp){
            Arrays.fill(row,-1);
        }
        int ans= f(coins,n,0,dp,amount);
        if(ans==(int)1e9)return -1;
        return ans;

    }
    public static int f(int[]coins,int n,int i,int[][]dp,int amount){
        int INF=(int)1e9;
        if(amount==0)return 0;
        if(i==n){
            return INF;
        }
        if(dp[i][amount] != -1) return dp[i][amount];
        int pick=INF;
        if(amount>=coins[i]){
         pick=1+f(coins,n,i,dp,amount-coins[i]);
        }
        int notpick=f(coins,n,i+1,dp,amount);
        return dp[i][amount]=Math.min(pick,notpick);
    }
}
