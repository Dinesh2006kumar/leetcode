class Solution {
    public int finalValueAfterOperations(String[] operations) {
        int X=0;
        for(String s:operations){
            if(s.equals("X++")){
                X++;
            }else if(s.equals("X--")){
                X--;
            }else if((s.equals("++X"))){
                ++X;
            }else{
                --X;
            }
        }
        return X;
    }
}