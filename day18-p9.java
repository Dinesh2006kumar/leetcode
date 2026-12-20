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
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> ans = new ArrayList<>();
        Queue<TreeNode> qu = new LinkedList<>();
        qu.offer(root);
        while(!qu.isEmpty()){
            int size = qu.size();
            long sum =0;
            for(int i=0;i<size;i++){
                TreeNode curr = qu.poll();
                sum+=curr.val;

                if(curr.left!=null){
                    qu.offer(curr.left);
                }

                if(curr.right!=null){
                    qu.offer(curr.right);
                }
            }
            double avg = (double)sum/size;
            ans.add(avg);
        }
        return ans;
    }
}