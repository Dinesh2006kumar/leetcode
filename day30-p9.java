class Solution {
    public int furthestDistanceFromOrigin(String moves) {
        int value1 =0;
        int value2 = 0;
        int value3 =0;
        for(int i=0;i<moves.length();i++){
            char ch = moves.charAt(i);
            if(ch=='R'){
                value1++;
            }
            if(ch=='L'){
                value2++;
            }
            if(ch=='_'){
                value3++;
            }
        }
        value3+=Math.abs(value1-value2);
        return value3;

    }
}