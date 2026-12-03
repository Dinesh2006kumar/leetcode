class Solution {
    public boolean areNumbersAscending(String s) {
        int prev = -1;
        int curr = 0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int num =0;
                while(i<s.length()&&Character.isDigit(s.charAt(i))){
                    num=num*10+(s.charAt(i)-'0');
                    i++;
                }
                curr = num;
                if(curr<=prev)return false;

                prev = curr;
            }
        }
        return true;
    }
}