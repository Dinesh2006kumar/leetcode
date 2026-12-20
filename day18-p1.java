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
    boolean isbalanced;
    public boolean isBalanced(TreeNode root) {
        isbalanced = true;
        heightBalanced(root);

        return isbalanced;
    }

    public int  heightBalanced(TreeNode root){
        if(root==null){
            return 0;
        }

        int left  = heightBalanced(root.left);
        int right = heightBalanced(root.right);
        int height = Math.abs(left-right);
        if(height>1){
            isbalanced = false;
        }
        return Math.max(left,right)+1;
    }

}