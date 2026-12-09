class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer>pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int stone:stones){
            pq.add(stone);
        }
        while(pq.size()>1){
            int x=pq.poll();
            int y=pq.poll();
            if(x>y){
                int target=x-y;
                pq.add(target);
            }
        }
        if(pq.isEmpty())return 0;
        return pq.peek();
        
    }
}
