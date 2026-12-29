/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer>list=new ArrayList<>();
        Queue<TreeNode>q=new LinkedList<>();
        if(root==null)return list;
        q.offer(root);
        if(q.isEmpty())return list ;
        while(!q.isEmpty()){
            int n=q.size();
            List<Integer>li=new ArrayList<>();
            for(int i=0;i<n;i++){
                  TreeNode curr=q.poll();
                if(i==n-1){
                    list.add(curr.val);
                }
                if(curr.left!=null)q.offer(curr.left);
                if(curr.right!=null)q.offer(curr.right);
            }
        }
        return list;
        
    }
}
