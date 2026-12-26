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
    int maxSum = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        inorder(root);
        return maxSum;
    }
    public int inorder(TreeNode root){
        if(root==null){
            return 0;
        }
        int left = Math.max(0,inorder(root.left));
        int right = Math.max(0,inorder(root.right));
        int sum = left+right+root.val;
        maxSum = Math.max(maxSum,sum);

        return root.val+Math.max(left,right);
    }
}