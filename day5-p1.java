
class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (st.length() > 0 &&
                calDiff(ch, st.charAt(st.length() - 1)) == 1) {

                st.deleteCharAt(st.length() - 1);

            } else {
                st.append(ch);
            }
        }

        return st.toString();
    }

    public int calDiff(char a, char b) {
        int diff = Math.abs(a - b);
        return Math.min(diff, 26 - diff);
    }
}
