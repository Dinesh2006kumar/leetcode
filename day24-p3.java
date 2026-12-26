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
    public boolean isEvenOddTree(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        if(root == null){
            return false;
        }

        q.offer(root);
        int j=0;
        while(!q.isEmpty()){
            int size = q.size();
            int miny = Integer.MAX_VALUE;
            int maxy = Integer.MIN_VALUE;
            for(int i=0;i<size;i++){
                TreeNode curr = q.poll();
                if(curr.left!=null){
                    q.offer(curr.left);
                }
                if(curr.right!=null){
                    q.offer(curr.right);
                }
                if(j%2==0){
                    if(curr.val <=maxy || curr.val%2==0){
                        return false;
                    }else{
                        maxy = curr.val;
                    }

                }else{
                    if(curr.val>=miny||curr.val%2!=0){
                        return false;
                    }else{
                        miny = curr.val;
                    }
                }
            }
            j++;
        }
        return true;
    }
}