class Solution {
    public String removeTrailingZeros(String num) {
       int index =num.length();
       for(int i = num.length()-1;i>=0;i--){
         char ch = num.charAt(i);
         if(ch=='0'){
            index = i;
         }else{
            break;
         }
       }
       return num.substring(0,index);   
    }
}