class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int[]left=new int[n];
        int[]right=new int[n];
        left[0]=height[0];
        for(int i=1;i<n;i++){
            left[i]=Math.max(left[i-1],height[i]);
        }
        right[n-1]=height[n-1];
        for(int i=n-2;i>=0;i--){
            right[i]=Math.max(right[i+1],height[i]);
        }
        int total=0;
        for(int i=0;i<n;i++){
            int mini=Math.min(left[i],right[i]);
            total+=mini-height[i];//missed height[i] as after getting the mini we need to fill only mini level water to avoid overflow so,subrwct with curren index of level of water
        }
        return total;


        
    }
}
