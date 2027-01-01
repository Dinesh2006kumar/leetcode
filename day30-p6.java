class Solution {
    public int minimumRecolors(String blocks, int k) {
        int minvalue = Integer.MAX_VALUE;
        for(int i=0;i<=blocks.length()-k;i++){
            int count =0;
            for(int j=i;j<i+k;j++){
                char ch = blocks.charAt(j);
                if(ch=='W'){
                    count++;
                }
            }
            minvalue = Math.min(count,minvalue);
        }
        return minvalue;
    }
}