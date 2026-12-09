class Solution {
    public int missingNumber(int[] nums) {
        List<Integer>list=new ArrayList<>();
        for(int num:nums){
            list.add(num);
        }
        int i=0;
        while(true){
            if(!list.contains(i)){
                return i;
            }
            else{
                i++;
            }
        }
      //  return -1;
    }
}
