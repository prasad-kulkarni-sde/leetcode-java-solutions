package Two_D_Arrays;

import java.util.ArrayList;
import java.util.List;

class Solution73 {
    public int[][] setZeroes(int[][] matrix) {
        int m= matrix.length;
        int n= matrix[0].length;
        int i=0,j=0;
        List<List<Integer>>list=new ArrayList<>();
        for( i=0;i<m;i++){
            for( j=0;j<n;j++){
                if(matrix[i][j]==0){
                    List<Integer>list1= new ArrayList<>();
                    list1.add(i);
                    list1.add(j);
                    list.add(list1);
                }
            }
        }
        for( i=0;i<list.size();i++){

            for(int k=0;k<m;k++){
                matrix[k][list.get(i).get(1)]=0;
            }

            for(int k=0;k<n;k++){
                matrix[list.get(i).get(0)][k]=0;
            }

        }


    return matrix;
    }
}
public class Two_D_73_Set_Matrix_Zeroes {
    public static void main(String[] args) {
        int[][]matrix={{1,1,1},{1,0,1},{1,1,1}};
        new Solution73().setZeroes(matrix);
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j]+" ");

            }
            System.out.println();

        }

    }
}
