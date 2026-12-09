class Solution {
    public int maxArea(int[] height) {
        int left=0;
        int right=height.length-1;
        int maxi=0;
        while(left<right){
            int width=right-left;
            int heights=Math.min(height[right],height[left]);
            int area=width*heights;
            maxi=Math.max(maxi,area);
            if(height[left]<height[right]){
                left++;
            }
            else{
                right--;
            }
        }
        return maxi;

        
    }
}
