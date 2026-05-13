package Two_D_Arrays;
class Solution867 {
    public int[][] transpose(int[][] matrix) {
        int[][]ans= new int[matrix[0].length][matrix.length];
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                ans[j][i]=matrix[i][j];
            }
        }
        return ans;

    }
}
public class Two_D_867_Transpose_Matrix {
    public static void main(String[] args) {
        int[][]arr = {{1,2,3},{4,5,6},{7,8,9}};
        int[][]arr3= new Solution867().transpose(arr);
        for (int[] ints : arr3) {
            for (int anInt : ints) {
                System.out.print(anInt + " ");
            }
            System.out.println();
        }

    }
}
