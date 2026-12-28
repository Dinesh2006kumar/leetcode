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
    public int widthOfBinaryTree(TreeNode root) {
        if(root==null){
            return 0;
        }
        int maxWidth = 0;
        Queue<TreeNode> q = new LinkedList<>();
        Queue<Long> index = new LinkedList<>();
        q.offer(root);
        index.offer(0L);
        while(!q.isEmpty()){
            int size = q.size();
            long first = index.peek();
            long last = 0;
            for(int i=0;i<size;i++){
                long idx = index.poll();
                last = idx;
                TreeNode curr = q.poll();
                if(curr.left!=null){
                    q.offer(curr.left);
                    index.offer(2*idx+1);
                } 
                if(curr.right!=null){
                    q.offer(curr.right);
                    index.offer(2*idx+2);
                }
            }

            maxWidth = Math.max(maxWidth,(int)(last-first+1));
        }
        return maxWidth;
    }
}