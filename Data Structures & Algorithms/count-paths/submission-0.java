class Solution {
    public static int f(int m,int n,int i,int j,int[][]dp){
        if(i>m||j>n)return 0;
        if(i==m||j==n)return 1;
        if(dp[i][j]!=-1)return dp[i][j];
        int left=f(m,n,i+1,j,dp);
        int right=f(m,n,i,j+1,dp);
        return dp[i][j]=left+right;
    }
    public int uniquePaths(int m, int n) {
        int[][]dp=new int[m][n];
        for(int[]row:dp){
            Arrays.fill(row,-1);
        }
        return f(m-1,n-1,0,0,dp);
        
        
    }
}
