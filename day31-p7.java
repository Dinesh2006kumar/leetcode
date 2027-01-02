class Solution {
    public boolean isSubstringPresent(String s) {
        String r = new StringBuilder(s).reverse().toString();
        for(int i=0;i<s.length()-1;i++){
            String st = s.substring(i,i+2);
            if(r.indexOf(st)!=-1){
                return true;
            }
        }
        return false;
    }
}