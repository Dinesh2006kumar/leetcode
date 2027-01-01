class Solution {
    public int countValidWords(String sentence) {
        String data[] = sentence.trim().split("\\s+");
        int count =0;
        if(sentence.trim().isEmpty()){
          return 0;
        }
        for(String s:data){
            boolean isValid = true;
            int hypen =0;
            for(int i=0;i<s.length();i++){
                char ch =s.charAt(i);
                if(ch=='-'){
                    if(i==0||i==s.length()-1){
                        isValid = false;
                        break;
                    }
                    if(!Character.isLowerCase(s.charAt(i-1)) ||
                       !Character.isLowerCase(s.charAt(i+1))){
                        isValid = false;
                        break;
                    }
                    hypen++;
                    if(hypen>1){
                        isValid = false;
                        break;
                    }
                }
                if(Character.isDigit(ch)){
                    isValid = false;
                    break;
                }
                if(ch=='!'||ch=='.'||ch==','){
                    if(i!=s.length()-1){
                        isValid = false;
                        break;
                    }
                }

            }
            if(isValid){
                count++;
            }
        }
        return count;
    }
}