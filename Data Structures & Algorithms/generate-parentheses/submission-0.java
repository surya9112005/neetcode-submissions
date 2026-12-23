class Solution {
    public List<String> generateParenthesis(int n) {
        List<String>list=new ArrayList<>();
         f(0,0,list,"",n);
         return list;
    }
    public void f(int open,int close,List<String>list,String sb,int n){
        if(sb.length()==2*n){
            list.add(sb);
            return;
        }
        if(open<n){
        f(open+1,close,list,sb+"(",n);
        }
        if(close<open){
            f(open,close+1,list,sb+")",n);
        }
    }
}
