class Solution {
    public int repeatedStringMatch(String a, String b) {
        int count =0;
        StringBuilder st =new StringBuilder();
        do{
             st.append(a);
            count++;
            String s = st.toString();
            if(s.indexOf(b)!=-1){
                return count;
            }

        }while(count<=((b.length()/a.length())+1));
        return -1;
    }
}