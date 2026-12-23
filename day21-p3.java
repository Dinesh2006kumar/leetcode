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
    int ans= 0;
    public int sumNumbers(TreeNode root) {
        inorder(root,0);
        return ans;
    }

    public void inorder(TreeNode root,int sum){
        if(root==null){
            return ;
        }
        sum=sum*10+root.val;
        if(root.left==null && root.right==null){
            ans+=sum;
            return ;
        }
        
        inorder(root.left,sum);
        inorder(root.right,sum);
    }
    
}