
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long prefix[] = new long[n];
        prefix[0] = nums[0];

        for(int i = 1; i < n; i++) {
            prefix[i] = nums[i] + prefix[i-1];
        }

        int index = 0;
        long min = Long.MAX_VALUE;

        for(int i = 0; i < n; i++) {
            long left = prefix[i] / (i + 1);

            long right = 0;

            if(i != n - 1) {
                right = (prefix[n-1] - prefix[i]) / (n-i-1);
            }

            long avg = Math.abs(left - right);

            if(avg < min) {
                min = avg;
                index = i;
            }
        }

        return index;
    }
}a