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
    public TreeNode trimBST(TreeNode root, int low, int high) {
        if(root==null){
            return null;
        }
        root.left = trimBST(root.left,low,high);
        root.right = trimBST(root.right,low,high);

        if(root.val<low ||root.val>high){
            return deleteNode(root,root.val);
        }
        return root;
    }

    public TreeNode deleteNode(TreeNode root,int value){
        if(root==null){
            return null;
        }
        if(root.val<value)root.left = deleteNode(root.left,value);
        if(root.val>value)root.right = deleteNode(root.right,value);
        if(root.left==null){
            return root.right;
        }
        if(root.right==null){
            return root.left;
        }
        TreeNode successor = root.right;
        while(successor.left!=null){
            successor=successor.left;
        }
        root.val = successor.val;
        root.right = deleteNode(root.right,successor.val);
        return root;
    }
}