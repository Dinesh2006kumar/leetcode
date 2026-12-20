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
    int sum =0;
    public int findTilt(TreeNode root) {
      calSum(root);
      return sum;  
    }

    public int calSum(TreeNode root){
        if(root==null){
            return 0;
        }
        int lefty = calSum(root.left);
        int righty = calSum(root.right);
        sum+=Math.abs(lefty-righty);
        return root.val+lefty+righty;
    }
}