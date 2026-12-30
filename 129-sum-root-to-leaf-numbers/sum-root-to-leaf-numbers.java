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
    public int dfs(TreeNode root,int current)
    {
        current=current*10+root.val;
        if(root.left==null && root.right==null)
        {
            return current;
        }
        int leftSum=0;
        int rightSum=0;
        if(root.left!=null)
        {
            leftSum=dfs(root.left,current);
        }
          if(root.right!=null)
        {
            rightSum=dfs(root.right,current);
        }
        return leftSum+rightSum;

    }
    public int sumNumbers(TreeNode root) {
        return dfs(root,0);
    }
}