class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<String>set=new HashSet<>();
        int m=board.length;
        int n=board[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                char ch=board[i][j];
                if(board[i][j]=='.')continue;
                String row = ch + " in row " + i;
               String col = ch + " in col " + j;
               String box = ch + " in box " + (i/3) + "-" + (j/3);
            
            if(set.contains(row)||set.contains(col)||set.contains(box))return false;
            set.add(row);
            set.add(col);
            set.add(box);
            }
        }
        return true;
        }
}
