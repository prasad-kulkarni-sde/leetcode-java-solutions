package Two_D_Arrays;
class Solution1572 {
    public int diagonalSum(int[][] mat) {
        int sum=0,i=0,j=mat.length-1;
        for(int k=0;k<mat.length;k++){
            if(i==j){
                sum+=mat[i++][k];
                j--;
            }
            else{
                sum+=mat[i++][k];
                sum+=mat[k][j--];
            }
        }
        return sum;

    }
}
public class Two_D_1572_Matrix_Diagonal_Sum {
    public static void main(String[] args) {
          int[][]mat = {{1,2,3},
        {4,5,6},
        {7,8,9}};
        System.out.println(new Solution1572().diagonalSum(mat));
    }
}
