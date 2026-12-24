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
    public int[] findFrequentTreeSum(TreeNode root) {
        postorder(root);
        int count =0;
        int maxy = Integer.MIN_VALUE;
        for(int key:ans.keySet()){
            if(ans.get(key)>maxy){
                count=1;
                maxy = ans.get(key);
            }else if(maxy==ans.get(key)){
                count++;
            }
        }
        int arr[]  = new int[count];
        int i=0;
        for(int key:ans.keySet()){
            if(maxy==ans.get(key)){
                arr[i++] = key;
            }
        }
        return arr;

    }
    public int postorder(TreeNode root){
        if(root==null){
            return 0;
        }
        int lefty = postorder(root.left);
        int righty = postorder(root.right);
        int total = root.val+lefty+righty;
        ans.put(total,ans.getOrDefault(total,0)+1);
        return total;
    }
}