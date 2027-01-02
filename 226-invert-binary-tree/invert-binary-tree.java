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
    public TreeNode invertTree(TreeNode root) {
        Queue<TreeNode> q=new ArrayDeque<>();
        if(root!=null)
        {
            q.offer(root);
        }
       
        while(!q.isEmpty()) 
        {
             int size=q.size();
           for(int i=1;i<=size;i++)
           {
             if(q.peek().left!=null)
             {
                q.offer(q.peek().left);
             }
             if(q.peek().right!=null)
             {
                q.offer(q.peek().right);
             }
             TreeNode curr=q.poll();
           
           
           
           TreeNode temp=curr.left;
           curr.left=curr.right;
           curr.right=temp;
           }
          

        }
        return root;
    }
}