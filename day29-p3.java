class Solution {
    public int finalPositionOfSnake(int n, List<String> commands) {
        int i=0;
        int j =0;

        for(String w:commands){
            if(w.equals("DOWN")){
                i++;
            }else if(w.equals("RIGHT")){
                j++;

            }else if(w.equals("UP")){
                i--;
            }else if(w.equals("LEFT")){
                j--;
            }
        }
        return (i*n)+j;
    }
}