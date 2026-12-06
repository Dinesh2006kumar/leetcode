class Solution {
    public int maxDifference(String s) {
       int freq[] = new int[26];
       for(int i=0;i<s.length();i++) {
        char ch = s.charAt(i);
        freq[ch-'a']++;
       }
       int even = Integer.MAX_VALUE;
       int odd = Integer.MIN_VALUE;

       for(int i=0;i<26;i++){
        if(freq[i]>0){
            if(freq[i]%2==0){
            even = Math.min(even,freq[i]);
        }else{
            odd = Math.max(odd,freq[i]);
        }
        }
       }
       return odd - even;
    }
}