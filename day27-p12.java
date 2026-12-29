class Solution {
    public List<String> commonChars(String[] words) {
        int freq1[] = freqcount(words[0]);
        for(int i=1;i<words.length;i++){
            int freq[] = freqcount(words[i]);
            for (int j = 0; j < 26; j++) {
                freq1[j] = Math.min(freq1[j], freq[j]);
            }
        }
        ArrayList<String> ans = new ArrayList<>();
        for(int i=0;i<26;i++){
            for(int j=0;j<freq1[i];j++){
                StringBuilder sb = new StringBuilder();
                sb.append((char)(i+'a'));
                ans.add(sb.toString());
            }
        }
        return ans;
    }
    public int[] freqcount(String s){
        int freq[] = new int[26];
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            freq[ch-'a']++;
        }
        return freq;
    }
}