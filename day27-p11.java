class Solution {
    public int countVowelSubstrings(String word) {
        int count = 0;
        for (int i = 0; i < word.length(); i++) {
            int[] freq = new int[5];
            int unique = 0;
            for (int j = i; j < word.length(); j++) {
                char ch = word.charAt(j);
                if (!isVowel(ch)) {
                    break;
                }
                int idx = "aeiou".indexOf(ch);
                if (freq[idx] == 0) {
                    unique++;
                }
                freq[idx]++;
                if (unique == 5) {
                    count++;
                }
            }
        }
        return count;
    }
    public boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i'
            || ch == 'o' || ch == 'u';
    }
}