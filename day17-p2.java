class Solution {
    public String longestPrefix(String s) {
      int result[] = calLps(s);
      return s.substring(0,result[s.length()-1]); 
    }
    public int[] calLps(String s){
        int i=1;
        int len = 0;
        int lps[] = new int[s.length()];
        while(i<s.length()){
            if(s.charAt(i)==s.charAt(len)){
                len++;
                lps[i]=len;
                i++;
            }else{
                if(len>0){
                    len = lps[len-1];
                }else{
                    len =0;
                    i++;
                }
            }
        }
        return lps;
    }
}