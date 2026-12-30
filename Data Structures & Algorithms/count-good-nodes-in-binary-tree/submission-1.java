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
    public int goodNodes(TreeNode root) {
        if(root==null)return 0;
        int count=0;
        Queue<Integer>maxi=new LinkedList<>();
        Queue<TreeNode>q=new LinkedList<>();
        q.offer(root);
        maxi.offer(root.val);
        while(!q.isEmpty()){
            int n=q.size();
            for(int i=0;i<n;i++){
                TreeNode x=q.poll();
                int curr=maxi.poll();
                if(x.val>=curr)count++;
                int max=Math.max(x.val,curr);
            
            if(x.left!=null){q.offer(x.left);
            maxi.offer(max);}
            if(x.right!=null){q.offer(x.right);
            maxi.offer(max);
            }
            }
        }
       
        return count;
        
        
    }
}
