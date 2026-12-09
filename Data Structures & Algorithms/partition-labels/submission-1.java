class Solution {
    public List<Integer> partitionLabels(String s) {
        HashMap<Character,Integer>map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map.put(ch,i);
        }
        int start=0;
        List<Integer>list=new ArrayList<>();
        //int start=0;
        int maxi=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            maxi=Math.max(maxi,map.get(ch));
            if(i==maxi){
                list.add(i-start+1);
                start=i+1;
            }
        }
        return list;
        
    }
}
