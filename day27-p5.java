class Solution {
    public List<String> cellsInRange(String s) {
        int start = s.charAt(0);
        int value1 = Character.getNumericValue(s.charAt(1));
        int end = s.charAt(3);
        int value2 = Character.getNumericValue(s.charAt(4));
        List<String> ans = new ArrayList<>();
        for(int i=start;i<=end;i++){
           
            for(int j=value1;j<=value2;j++){
                 StringBuilder sb = new StringBuilder();
                 sb.append((char)(i)).append(j);
                 ans.add(sb.toString());
            }
            
        }
        return ans;
    }
}