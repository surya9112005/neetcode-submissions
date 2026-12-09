class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int len=s1.length();
        char[]chi=s1.toCharArray();
        Arrays.sort(chi);
        for(int i=0;i<=s2.length()-len;i++){
            String si=s2.substring(i,i+len);
            char[]ch=si.toCharArray();
            Arrays.sort(ch);
            if(Arrays.equals(chi, ch))return true;
        }
        return false;
    }
}
