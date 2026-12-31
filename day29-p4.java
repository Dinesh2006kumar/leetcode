class Solution {
    public boolean checkTwoChessboards(String coordinate1, String coordinate2) {
        int value1 = coordinate1.charAt(0)-'a';
        int value2 = Integer.parseInt(coordinate1.substring(1));
        int value3 = coordinate2.charAt(0)-'a';
        int value4 = Integer.parseInt(coordinate2.substring(1));

        return (value1+value2)%2==(value3+value4)%2;
    }
}