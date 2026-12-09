class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        PriorityQueue<Integer>pq=new PriorityQueue<>(
            (a,b)->map.get(b)-map.get(a)
        );
        pq.addAll(map.keySet());
        int[]arr=new int[k];
        int count=0;
        while(count<k){
            arr[count]=pq.poll();
            count++;
        }
        return arr;
    }
}
