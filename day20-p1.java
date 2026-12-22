class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];
        int count = 0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            freq[ch-'a']++;
        }
        for(int i=0;i<26;i++){
            if(freq[i]>0){
                count++;
            }
        }
        int nu =0;
        int del = count - k;
        Arrays.sort(freq);
        for(int i=26-1-k;i>=0;i--){
            nu+=freq[i];
        }
        return nu;
    }
}