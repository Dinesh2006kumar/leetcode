class Solution {
    public String greatestLetter(String s) {
        int freq1[] = new int[26];
        int freq2[] = new int[26];
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch>='a' && ch<='z'){
                freq1[ch-'a']++;
            }else{
                freq2[ch-'A']++;
            }
        }
        for(int i=25;i>=0;i--){
            if(freq1[i]>0 && freq2[i]>0){
                return String.valueOf((char)('A' + i));
            }
        }
        return "";
    }
}