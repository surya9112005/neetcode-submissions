class Solution {
    public void setZeroes(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        int tag=100000007;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(matrix[i][j]==0){
                    int curr=0;
                    while(curr<m){
                        if(matrix[curr][j]!=0){
                            matrix[curr][j]=tag;
                        }
                        curr++;
                    }
                    int prev=0;
                    while(prev<n){
                        if( matrix[i][prev]!=0){
                            matrix[i][prev]=tag;
                        }
                        prev++;
                    }
                }
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(matrix[i][j]==tag){
                    matrix[i][j]=0;
                }
            }
        }
        
    }
}
