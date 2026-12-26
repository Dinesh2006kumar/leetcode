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
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        return construct(nums, 0, nums.length - 1);
    }

    public TreeNode construct(int[] nums, int low, int high) {

        if (low > high) {
            return null;
        }

        int index = findMax(nums, low, high);

        TreeNode root = new TreeNode(nums[index]);

        root.left = construct(nums, low, index - 1);
        root.right = construct(nums, index + 1, high);

        return root;
    }

    public int findMax(int[] nums, int low, int high) {
        int max = Integer.MIN_VALUE;
        int index = -1;

        for (int i = low; i <= high; i++) {
            if (nums[i] > max) {
                max = nums[i];
                index = i;
            }
        }

        return index;
    }
}