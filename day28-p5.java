class Solution {
    public int mostWordsFound(String[] sentences) {
        int maxl = Integer.MIN_VALUE;
        for(int i=0;i<sentences.length;i++){
            int len = sentences[i].split(" ").length;
            maxl = Math.max(maxl,len);
        }
        return maxl;
    }
}