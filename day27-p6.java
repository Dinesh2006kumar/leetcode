class Solution {
    public boolean squareIsWhite(String coordinates) {
        int num1  = coordinates.charAt(0)-'a';
        int num2 = Character.getNumericValue(coordinates.charAt(1));
        if((num1%2==0&&num2%2==0)||(num1%2!=0 &&num2%2!=0)){
            return true;
        }
        return false;
    }
}