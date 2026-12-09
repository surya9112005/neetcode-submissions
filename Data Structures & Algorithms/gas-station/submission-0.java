class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int total=0;
        int outer=0;
        int index=0;
        for(int i=0;i<gas.length;i++){
            total+=gas[i]-cost[i];
            outer+=gas[i]-cost[i];
            if(outer<0){
                index=i+1;
                outer=0;
            }
        }
        if(total>=0)return index;
        return -1;
        
    }
}
