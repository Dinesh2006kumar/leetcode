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
    ArrayList<String> ans = new ArrayList<>();
    public String smallestFromLeaf(TreeNode root) {
        StringBuilder st = new StringBuilder();
        preorder(root,st);
        String smallest = ans.get(0);

        for (String s:ans) {
            if (s.compareTo(smallest) < 0) {
                smallest = s;
            }
        }
        return smallest;
    }
    public void preorder(TreeNode root,StringBuilder st){
        if(root==null){
            return ;
        }

        char ch = (char)(root.val+'a');
        st.append(ch);
        if(root.left==null && root.right==null){
            ans.add(new StringBuilder(st).reverse().toString());
        }
        preorder(root.left,st);
        preorder(root.right,st);
        st.deleteCharAt(st.length()-1);
    }
}