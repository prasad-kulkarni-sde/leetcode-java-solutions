package Two_D_Arrays;

import java.util.ArrayList;
import java.util.List;

class Solution54 {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer>list= new ArrayList<>();
        int count=0,r=matrix.length,c=matrix[0].length,tr=0,lr=0,br=r-1,rr=c-1;
        while(count< (r*c)){
            for(int i= lr;i<=rr;i++){
                list.add(matrix[tr][i]);
                count++;
            }
            tr++;
            for(int i=tr;i<=br && count< (r*c);i++){
                list.add(matrix[i][rr]);
                count++;
            }
            rr--;
            for(int i=rr;i>=lr && count< (r*c) ;i--){
                list.add(matrix[br][i]);
                count++;
            }
            br--;
            for(int i=br;i>=tr && count< (r*c) ;i--){
                list.add(matrix[i][lr]);
                count++;
            }
            lr++;
        }
        return list;

    }
}
public class Two_D_Med_54_Spiral_Matrix {
    public static void main(String[] args) {
        int[][]matrix = {{1,2,3},{4,5,6},{7,8,9}};
        System.out.println(new Solution54().spiralOrder(matrix));

    }
}
