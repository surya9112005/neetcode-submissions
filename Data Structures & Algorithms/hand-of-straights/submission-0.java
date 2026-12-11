class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        TreeMap<Integer,Integer>map=new TreeMap<>();
        for(int num:hand){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        while(!map.isEmpty()){
            int first=map.firstKey();
            for(int i=0;i<groupSize;i++){
                int p=i+first;
                if(!map.containsKey(p))return false;
                map.put(p,map.get(p)-1);
                if(map.get(p)==0){
                    map.remove(p);
                }
            }
        }
        return true;

    }
}
