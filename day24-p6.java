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
    ArrayList<Integer> ans = new ArrayList<>();
    int i=0;
    public void recoverTree(TreeNode root) {
      inorder(root);
      Collections.sort(ans);
      inordervalid(root);


    }

    public void inorder(TreeNode root){
        if(root==null){
            return ;
        }

        inorder(root.left);
        ans.add(root.val);
        inorder(root.right);
    }

    public void inordervalid(TreeNode root){
        if(root==null){
            return ;
        }
        inordervalid(root.left);
        root.val = ans.get(i++);
        inordervalid(root.right);
    }

}