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
    ArrayList<Integer> arr = new ArrayList<>();
    int i=0;
    int total =0;
    public TreeNode convertBST(TreeNode root) {
        inorder(root);
        for(int num:arr){
            total+=num;
        }
        swap(root);
        return root;

    }
    public void inorder(TreeNode root){
        if(root==null){
            return;
        }
        inorder(root.left);
        arr.add(root.val);
        inorder(root.right);
    }

    public void swap(TreeNode root){
        if(root==null){
            return ;
        }
        swap(root.left);
        if(i==0){
            root.val = total;
            i++;
        }else{
            total = total - arr.get(i-1);
            root.val = total;
            i++; 
        }
        swap(root.right);
    }
}