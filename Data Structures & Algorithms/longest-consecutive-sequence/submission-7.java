class Solution {
    public int longestConsecutive(int[] nums) {
       if(nums == null || nums.length == 0) return 0;
      if(nums.length == 1) return 1;
        Arrays.sort(nums);
        //1 2 3 
        int count=1;
        int maxi=0;
        for(int i=1;i<nums.length;i++){
            if(nums[i-1]==nums[i])continue;
            if(nums[i-1]==nums[i]-1){
                count++;
            }
            else{
                count=1;
            }
            maxi=Math.max(count,maxi);
            
        }//for single element we need to check 1 
        maxi=Math.max(count,maxi);
        return maxi;
        
    }
}
