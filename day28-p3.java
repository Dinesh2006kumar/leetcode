class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        int freq[] = new int[26];
        for(int i=0;i<allowed.length();i++){
            char ch = allowed.charAt(i);
            freq[ch-'a']++;
        }
        int count =0;
        for(String s:words){
            boolean isValid = true;
            for(int i=0;i<s.length();i++){
                char ch = s.charAt(i);
                if(freq[ch-'a']==0){
                    isValid = false;
                    break;
                }
            }
            if(isValid){
                count++;
            }
        }
        return count;
    }
}