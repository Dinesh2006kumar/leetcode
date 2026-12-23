class Solution {
    public long appealSum(String s) {
        int freq[] = new int[26];
        for(int i=0;i<26;i++){
            freq[i] = -1;
        }
        long sum =0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            sum+=(long)(i-freq[ch-'a'])*(s.length()-i);
            freq[ch-'a'] = i;
        }
        return sum;
    }
}