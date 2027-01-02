class Solution {
    public String largestGoodInteger(String num) {
        String result ="";
        int max = -1;
        for(int i=1;i<num.length()-1;i++){
            char ch1 = num.charAt(i-1);
            char ch2 = num.charAt(i);
            char ch3 = num.charAt(i+1);
            if(ch1==ch2 && ch2==ch3){
                int n = Integer.parseInt(num.substring(i-1,i+2));
                if(n>max){
                    max = n;
                    result = num.substring(i-1,i+2);
                }
            }
        }
        return result;
    }
}