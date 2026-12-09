class Solution {
    public int characterReplacement(String s, int k) {
        int maxi=0;
        int freq=0;
        int left=0;
        HashMap<Character,Integer>map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
            freq=Math.max(freq,map.get(ch));
            while(i-left+1-freq>k){
              char c=s.charAt(left);
              map.put(c,map.get(c)-1);
              if(c==0){
                map.remove(c);
              }
                left++;
            }
            maxi=Math.max(maxi,i-left+1);
        }
return maxi;
        
    }
}
