
class Solution {
    public int getLucky(String s, int k) {
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            int num = s.charAt(i)-'a'+ 1;
            sum += num / 10;
            sum += num % 10;
        }
        while (k > 1) {
            int temp = 0;
            while (sum != 0) {
                temp += sum % 10;
                sum /= 10;
            }
            sum = temp;
            k--;
        }
        return sum;
    }
}
