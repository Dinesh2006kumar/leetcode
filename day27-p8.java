class Solution {
    public boolean checkIfPangram(String sentence) {
       boolean freq[] = new boolean[26];
       if(sentence.length()<26){
        return false;
       }
       for(int i=0;i<sentence.length();i++){
        char ch = sentence.charAt(i);
        freq[ch-'a']=true;
       } 
       for(int i=0;i<26;i++){
        if(!freq[i]){
            return false;
        }
       }
       return true;
    }
}