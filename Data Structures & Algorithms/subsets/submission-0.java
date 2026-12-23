class Solution {
    List<List<Integer>>li=new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        int n=nums.length;
       List<Integer>list=new ArrayList<>();
       f(nums,n,list,0);
       return li;
    }
    public void f(int[]nums,int n,List<Integer>list,int i){
        if(i==n){
            li.add(new ArrayList<>(list));
            return;
        }
          //first add the 0th element 
          list.add(nums[i]);
          f(nums,n,list,i+1);
          //which will cause 1,2,3
          //now backtrack
          list.remove(list.size()-1);
          //3 is removed 
          //but i is 2nd index
          //to hit the base case you need to make sure the pointer hits the last index
          //so
          f(nums,n,list,i+1);
          //now it hits base case 
          //then again 2 is rmoed and 3 is asses like that 1 is removed or not picked 2,3, then finally base case
          //base case is if i=n add the list and return 
    }
}
