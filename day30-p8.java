class Solution {
    public boolean isAcronym(List<String> words, String s) {
        if(words.size()!=s.length()){
            return false;
        }
        for(int i=0;i<words.size();i++){
            String s1 = words.get(i).substring(0,1);
            String s2 = s.substring(i,i+1);
            if(!s1.equals(s2)){
                return false;
            }
        }
        return true;
    }
}