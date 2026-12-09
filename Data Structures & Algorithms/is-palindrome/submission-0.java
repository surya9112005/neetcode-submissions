class Solution {
    public boolean isPalindrome(String s) {
        int left=0;
        int right=s.length()-1;
        return f(left,right,s);
        
    }
    public static boolean f(int left, int right, String s) {

    if(left >= right) return true;

    if(!Character.isLetterOrDigit(s.charAt(left)))
        return f(left+1, right, s);

    if(!Character.isLetterOrDigit(s.charAt(right)))
        return f(left, right-1, s);

    if(Character.toLowerCase(s.charAt(left)) !=
       Character.toLowerCase(s.charAt(right)))
        return false;

    return f(left+1, right-1, s);
}
}
