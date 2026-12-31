class Solution {
    public int percentageLetter(String s, char letter) {
        int freq[] = new int[26];
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            freq[ch-'a']++;
        }
        int value = freq[letter-'a'];
        int avg = (int)(value*100)/s.length();
        return avg;
    }
}