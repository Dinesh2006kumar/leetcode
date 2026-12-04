class Solution {
    public int firstMatchingIndex(String s) {
        int index=-1;
        for(int i=0;i<(s.length()/2)+1;i++){
           if(s.charAt(i)==s.charAt(s.length()-i-1))return i;
        }
        return index;
    }
}