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
    public TreeNode addOneRow(TreeNode root, int val, int depth) {
        if(depth == 1){
            TreeNode newnode = new TreeNode(val);
            newnode.left = root;
            return newnode;
        }
        Queue<TreeNode> q = new LinkedList<>();
        if(root == null){
            return null;
        }
        int dep = 1;
        q.offer(root);
        while(!q.isEmpty()){
            int size = q.size();
            if(dep == depth - 1){
                for(int i = 0; i < size; i++){
                    TreeNode curr = q.poll();
                    TreeNode leftNode = new TreeNode(val);
                    TreeNode rightNode = new TreeNode(val);
                    TreeNode lefty = curr.left;
                    TreeNode righty = curr.right;
                    curr.left = leftNode;
                    curr.right = rightNode;
                    leftNode.left = lefty;
                    rightNode.right = righty;
                }
                break;
            }
            for(int i = 0; i < size; i++){
                TreeNode curr = q.poll();
                if(curr.left != null){
                    q.offer(curr.left);
                }
                if(curr.right != null){
                    q.offer(curr.right);
                }
            }
            dep++;
        }
        return root;
    }
}