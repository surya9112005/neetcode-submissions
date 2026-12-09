class Solution {
    public int jump(int[] nums) {
        int next=0;
        int total=0;
        int maxi=0;
        int count=0;
        for(int i=0;i<nums.length-1;i++){
          total=i+nums[i];//acc to question keep the index till i-1 or else anerror is coming 
          maxi=Math.max(maxi,total);
          if(i==next){
            next=maxi;
            count++;
          }

        }
        return count;
    }
}
