class Solution {
    public int maxProduct(int[] nums) {
        int maxi=Integer.MIN_VALUE;;
        int prod=1;
        int prod1=1;
        int maxi1=Integer.MIN_VALUE;;
        for(int i=0;i<nums.length;i++){
            prod*=nums[i];
            maxi=Math.max(maxi,prod);
            if(prod==0)prod=1;
        }
        for(int i=nums.length-1;i>=0;i--){
            prod1*=nums[i];
             maxi1=Math.max(maxi1,prod1);
            if(prod1==0)prod1=1;
        }
        return Math.max(maxi,maxi1);
    }
}
