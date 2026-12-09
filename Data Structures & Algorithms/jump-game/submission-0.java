class Solution {
    public boolean canJump(int[] nums) {
        int target=nums.length;
        int maxi=0;
        for(int i=0;i<nums.length;i++){
            if(i>maxi)return false;
            int jump=i+nums[i];
            maxi=Math.max(maxi,jump);
        }
        return true;
        
    }
}
