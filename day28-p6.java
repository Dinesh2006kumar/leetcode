class Solution {
    public boolean checkDistances(String s, int[] distance) {
        boolean isVisit[] = new boolean[26];
        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int idx = ch - 'a';
            if(isVisit[idx]) {
                continue;
            }
            int len = distance[idx] + 1;
            if(i + len >= s.length() || s.charAt(i + len) != ch) {
                return false;
            }
            isVisit[idx] = true;
        }
        return true;
    }
}