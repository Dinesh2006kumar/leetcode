import java.util.*;
class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        int rmin[] = new int[matrix.length];
        int cmax[] = new int[matrix[0].length];
        for(int i=0;i<matrix.length;i++){
            rmin[i] = Integer.MAX_VALUE;
        }
        for(int i=0;i<matrix.length;i++){
            int maxy = Integer.MAX_VALUE;
            for(int j=0;j<matrix[i].length;j++){
                maxy = Math.min(maxy,matrix[i][j]);
                cmax[j] = Math.max(cmax[j],matrix[i][j]);
            }
            rmin[i] = maxy;
        }
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(rmin[i]==matrix[i][j]&&cmax[j]==matrix[i][j]){
                    ans.add(matrix[i][j]);
                }
            }
        }
        return ans;
    }
}