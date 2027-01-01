class Solution {
    public int rearrangeCharacters(String s, String target) {
        int value =Integer.MAX_VALUE;
        int freq1[] = freqC(s);
        int freq2[] = freqC(target);
        for(int i=0;i<26;i++){
            if(freq2[i]!=0){
                freq1[i] = freq1[i]/freq2[i];
                value = Math.min(value,freq1[i]);
            }
        }
        return value;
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