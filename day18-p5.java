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
    int mindDiff = Integer.MAX_VALUE;
    TreeNode prev = null;
    public int getMinimumDifference(TreeNode root) {
       minddiff(root);
       return mindDiff; 
    }

    public void minddiff(TreeNode root){
        if(root==null){
            return ;
        }
        minddiff(root.left);

        if(prev!=null){
            mindDiff=Math.min(mindDiff,Math.abs(prev.val-root.val));
        }
        prev = root;
        minddiff(root.right);
    }
}