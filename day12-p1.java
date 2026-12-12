class Solution {
    public long maxProduct(int[] nums) {
        long max1 = Long.MIN_VALUE;
        long max2 = Long.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            int value = Math.abs(nums[i]);
            if(value>max1){
                max2=max1;
                max1 = value;
            }else if(value>max2 && value<=max1){
                max2 = value;
            }
        }
        return max1*max2*100000;

    }
}