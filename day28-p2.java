class Solution {
    public int maxLengthBetweenEqualCharacters(String s) {
        int maxl= -1;
        for(int i=0;i<s.length();i++){
            int j =s.length()-1;
            char ch1 = s.charAt(i);
            while(j>i){
                char ch = s.charAt(j);
                if(ch1==ch){
                    maxl = Math.max(maxl,j-i-1);

                }
                j--;
            }
        }
        return maxl;
    }
}