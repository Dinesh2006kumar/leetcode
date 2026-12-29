class Solution {
    public String truncateSentence(String s, int k) {
        int index = 0;
        if(k==0){
            return s;
        }
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==' '){
                k--;
            }
            if(k==0){
                index= i;
                break;
            }
        }
        if(index==0){
            return s;
        }
        return s.substring(0,index);
    }
}