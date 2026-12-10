class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> ans = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            ans.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int value = ans.get(operations[i][0]);
            nums[value] =  operations[i][1];
            ans.remove(operations[i][0]);
            ans.put(operations[i][1],value);
        }
        return nums;
    }
}