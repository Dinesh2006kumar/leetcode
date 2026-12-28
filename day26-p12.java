class Solution {
    public int countAsterisks(String s) {
        int count =0;
        int asCount =0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch=='|'){
                count++;
            }
            if(count%2==0){
                if(ch=='*'){
                    asCount++;
                }
            }
        }
        return asCount;
    }
}