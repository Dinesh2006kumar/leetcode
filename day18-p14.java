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
    boolean isValid = true;
    public boolean isUnivalTree(TreeNode root) {
        if(root==null){
            return true;
        }
        int valu = root.val;
        inorder(root,valu);
        return isValid;
    }
    public void inorder(TreeNode root,int valu){
        if(root==null){
            return ;
        }
        inorder(root.left,valu);
        if(root.val!=valu){
            isValid=false;
        }
        inorder(root.right,valu);
    }
}