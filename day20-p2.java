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
    public boolean hasPathSum(TreeNode root, int targetSum) {
       return inorder(root,0,targetSum);
    }
    public boolean inorder(TreeNode root,int value,int targetSum){
         if(root == null){
            return false;
        }
        value=value+root.val;
        if(root.left==null && root.right==null){
            if(value==targetSum){
                return true;
            }
        }
       return inorder(root.left,value,targetSum)||inorder(root.right,value,targetSum);
    }
}