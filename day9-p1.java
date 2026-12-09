import java.util.*;

class Solution {
    public int findShortestSubArray(int[] nums) {

        HashMap<Integer, Integer> freq = new HashMap<>();
        HashMap<Integer, Integer> first = new HashMap<>();
        HashMap<Integer, Integer> last = new HashMap<>();

        int max = 0;

        for (int i = 0; i < nums.length; i++) {

            int num = nums[i];

            freq.put(num, freq.getOrDefault(num, 0) + 1);

            if (!first.containsKey(num)) {
                first.put(num, i);
            }

            last.put(num, i);

            max = Math.max(max, freq.get(num));
        }

        int ans = nums.length;

        for (int key : freq.keySet()) {

            if (freq.get(key) == max) {

                int length = last.get(key) - first.get(key) + 1;

                ans = Math.min(ans, length);
            }
        }

        return ans;
    }
}