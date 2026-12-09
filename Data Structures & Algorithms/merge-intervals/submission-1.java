class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)->Integer.compare(a[0],b[0]));
        List<int[]>list=new ArrayList<>();
        list.add(intervals[0]);
        for(int i=1;i<intervals.length;i++){
            int[]arr=list.get(list.size()-1);
            int end=arr[1];
            int curr=intervals[i][0];
            if(end>=curr){
                arr[1]=Math.max(end,intervals[i][1]);//see this line as you did update with the list you should update the array index not list directly
            }
            else{
                list.add(intervals[i]);
            }

        }
        return list.toArray(new int[list.size()][]);
        
    }
}
