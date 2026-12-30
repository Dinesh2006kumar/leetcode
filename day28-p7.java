class Solution {
    public boolean isCircularSentence(String sentence) {
        String data[] = sentence.split(" ");
        if(data.length==1){
            return data[0].charAt(0)==data[0].charAt(data[0].length()-1);
        }
        for(int i=1;i<data.length;i++){
            if(data[i-1].charAt(data[i-1].length()-1)!=data[i].charAt(0)){
                return false;
            }
            if(i==data.length-1){
                if(data[i].charAt(data[i].length()-1)!=data[0].charAt(0)){
                    return false;
                }
            }
        }
        return true;
    }
}