class Solution {
    List<List<Integer>>li=new ArrayList<>();
    public List<List<Integer>> combinationSum(int[] nums, int 
 target) {
    int n=nums.length;
    List<Integer>list=new ArrayList<>();
     f(nums,target,n,0,list);
    return li;
    }

    public void  f(int[]nums,int t,int n,int j,List<Integer>list){
       // if(i==n)return;//if i reaches the last index the combiantion may or may not be found  return but if last index is making t 0 it is add not adding so bring t==0 upwards  
        if(t==0){
            li.add( new ArrayList<>(list));
            return;
        }
        if(j==n)return;
        for(int i=j;i<n;i++){
            if(t>=nums[i]){
                list.add(nums[i]);//can do this but if it not there and need ot backtrack would give error 
                f(nums,t-nums[i],n,i,list);//use i as the poniter not j mistake 
         //   f(nums,t,n,list);//here if you see your not moving the pointer to next index as the paarmeneter intizalize in the fucntion //so you neeed to modify the paramenter
         //    f(nums,t-nums[i],n,i+1,list);//this is not work required when used for loop
             //modifed the fucntion 
             //now write the base case here 
             //base case written 
             //now we need to find th eother possible combination so backtrack 
             list.remove(list.size()-1);
            }
    }
    }

}
