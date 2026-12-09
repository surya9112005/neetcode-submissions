class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[1],b[1]));
        List<int[]>list=new ArrayList<>();
        list.add(intervals[0]);
        int count=0;
        for(int i=1;i<intervals.length;i++){
            int[]arr=list.get(list.size()-1);
            int end=arr[1];
            int start=intervals[i][0];
            if(end>start){
                count++;
            }
            else{
                list.add(intervals[i]);
            }
        }
        return count;
    }
}
