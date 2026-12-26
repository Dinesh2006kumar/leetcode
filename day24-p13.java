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
    int index = 0;
    HashMap<Integer,Integer>in = new HashMap<>();
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i=0;i<inorder.length;i++){
            in.put(inorder[i],i);
        }
        return builtTree(preorder,0,inorder.length-1);
    }
    public TreeNode builtTree(int[] preorder,int low,int high){
        if(low>high){
            return null;
        }
        int rootval = preorder[index++];
        TreeNode root = new TreeNode(rootval);

        int id = in.get(rootval);
        root.left  = builtTree(preorder,low,id-1);
        root.right = builtTree(preorder,id+1,high);

        return root;
    }
}