class Solution {
    List<List<Integer>>li=new ArrayList<>();
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        List<Integer>list=new ArrayList<>();
         f(nums,0,n,list);
        return li;
    }
    public void f(int[]nums,int i,int n,List<Integer>list){
        if(i==n){
            List<Integer>temp=new ArrayList<>(list);
            if(!li.contains(temp)){
                li.add(temp);
            }
            return;
        }
        list.add(nums[i]);
        f(nums,i+1,n,list);
        list.remove(list.size()-1);
        f(nums,i+1,n,list);
    }
}
