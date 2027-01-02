class Solution {
    public List<Integer> findWordsContaining(String[] words, char x) {
       List<Integer> ans = new ArrayList<>();
        int z =0;
       for(String s:words){
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch==x){
                ans.add(z);
                break;
            }
        }
        z++;
       }   
       return ans;
    }
}