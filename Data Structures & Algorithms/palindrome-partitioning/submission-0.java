class Solution {
    List<List<String>>li=new ArrayList<>();
    public List<List<String>> partition(String s) {
        int n=s.length();
        List<String>list=new ArrayList<>();
        f(s,0,list);
        return li;
    }
    public void f(String s,int i,List<String>lis){
        if(i==s.length()){
            li.add(new ArrayList<>(lis));
        }
        for(int j=i;j<s.length();j++){//move j pointer not i you mvoved i i s always staic  
            String pali=s.substring(i,j+1);
            if(fi(pali)){
                lis.add(pali);
                f(s,j+1,lis);
                lis.remove(lis.size()-1);
            }

        }
    }
    public boolean fi(String pali){
        int left=0;
        int right=pali.length()-1;
        while(left<=right){
              if(pali.charAt(left)!=pali.charAt(right))return false;
              left++;
              right--;

        }
          return true;
    }
}
