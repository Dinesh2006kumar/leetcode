class Solution {
    public boolean checkAlmostEquivalent(String word1, String word2) {
        int freq1[] = freqC(word1);
        int freq2[] = freqC(word2);
        for(int i=0;i<26;i++){
            int diff = Math.abs(freq1[i]-freq2[i]);
            if(diff>3){
                return false;
            }
        }
        return true;
    }
    public int[] freqC(String word){
        int freq[] = new int[26];
       for(int i=0;i<word.length();i++){
        char ch = word.charAt(i);
        freq[ch-'a']++;
        }
        return freq;
    }
}