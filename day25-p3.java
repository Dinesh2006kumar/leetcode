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
    int max = Integer.MIN_VALUE;
    public int maxAncestorDiff(TreeNode root) {
        int miny = Integer.MAX_VALUE;
        int maxy =Integer.MIN_VALUE;
        preorder(root,maxy,miny);
        return max; 
    }
     public void preorder(TreeNode root,int maxy,int miny){
        if(root==null){
            return ;
        }
        miny = Math.min(miny,root.val);
        maxy = Math.max(maxy,root.val);
        max = Math.max(max,Math.max(Math.abs(root.val-miny),Math.abs(root.val-maxy)));
        preorder(root.left,maxy,miny);
        preorder(root.right,maxy,miny);

    }
}