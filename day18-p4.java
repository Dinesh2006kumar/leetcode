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
    HashMap<Integer,Integer> ans = new HashMap<>();
    int maxy = Integer.MIN_VALUE;
    public int[] findMode(TreeNode root) {
        int count =0;
        findmode(root);
        for(int val:ans.keySet()){
            if(ans.get(val)==maxy){
                count++;
            }
        }
        int[] an = new int[count];
        int i=0;
        for(int val:ans.keySet()){
            if(ans.get(val)==maxy){
                an[i++]=val;
            }
        }
        return an;
    }

    public void findmode(TreeNode root){
        if(root==null){
            return ;
        }
        int valu = root.val;
        ans.put(valu,ans.getOrDefault(valu,0)+1);
        maxy = Math.max(maxy,ans.get(valu));
        findmode(root.right);
        findmode(root.left);

    }
}