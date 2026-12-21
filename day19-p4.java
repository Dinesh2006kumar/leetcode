/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    TreeNode node = null;
    public final TreeNode getTargetCopy(final TreeNode original, final TreeNode cloned, final TreeNode target) {
         inorder(original,cloned,target);
         return node;
    }

    public void inorder(final TreeNode original, final TreeNode cloned, final TreeNode target){
        if(original==null){
            return ;
        }

        inorder(original.left,cloned.left,target);
        if(original==target){
            node = cloned;
            return;
        }
        inorder(original.right,cloned.right,target);
    }
}