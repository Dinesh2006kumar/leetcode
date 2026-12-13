class Solution {
    public String replaceDigits(String s) {
       StringBuilder ans = new StringBuilder();
       ans.append(s.charAt(0));
       for(int i=1;i<s.length();i=i+2){
        int num = Character.getNumericValue(s.charAt(i));
        char ch = (char)(s.charAt(i-1)+num);
        ans.append(ch);
        if((i+1)<s.length()){
            ans.append(s.charAt(i+1));
        }
       } 
       return ans.toString();
    }
}