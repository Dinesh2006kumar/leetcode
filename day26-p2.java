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
    int c =0;
    public int averageOfSubtree(TreeNode root) {
        if(root==null){
            return 0;
        }
        int count = countNode(root);
        int sum = sumNode(root);
        int avg = sum/count;
        if(avg==root.val){
            c++;
        }
        averageOfSubtree(root.left);
        averageOfSubtree(root.right);
        return c;

    }
    public int countNode(TreeNode root){
        if(root==null){
            return 0;
        }
        return 1+countNode(root.left)+countNode(root.right);
    }
    public int sumNode(TreeNode root){
        if(root==null){
            return 0;
        }
        return root.val+sumNode(root.left)+sumNode(root.right);
    }
}