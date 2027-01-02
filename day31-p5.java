class Solution {
    public List<String> splitWordsBySeparator(List<String> words, char separator){
        List<String> ans = new ArrayList<>();
        for(int i=0;i<words.size();i++){
            StringBuilder sb = new StringBuilder();
            for(int j=0;j<words.get(i).length();j++){
                char ch = words.get(i).charAt(j);
                if(ch==separator){
                    if(sb.length()!=0){
                        ans.add(sb.toString());
                    }
                    sb.setLength(0);
                }else{
                    sb.append(ch);
                }

            }
            if(sb.length()!=0){
                ans.add(sb.toString());
            }
        }
        return ans;
    }
}