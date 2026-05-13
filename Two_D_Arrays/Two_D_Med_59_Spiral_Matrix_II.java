package Two_D_Arrays;
class Solution59 {
    public int[][] generateMatrix(int n) {
        int[][] matrix= new int[n][n];
        int count=1,tr=0,lr=0,br=n-1,rr=n-1;
        while(count<= (n*n)){
            for(int i= lr;i<=rr;i++){
                matrix[tr][i]=count++;
            }
            tr++;
            for(int i=tr;i<=br && count<= (n*n);i++){
                matrix[i][rr]=count++;
            }
            rr--;
            for(int i=rr;i>=lr && count<= (n*n) ;i--){
                matrix[br][i]=count++;
            }
            br--;
            for(int i=br;i>=tr && count<= (n*n) ;i--){
                matrix[i][lr]=count++;
            }
            lr++;
        }
        return matrix;

    }
}

public class Two_D_Med_59_Spiral_Matrix_II {
    public static void main(String[] args) {
        int [][]arr3= new Solution59().generateMatrix(5);
        for (int[] ints : arr3) {
            for (int anInt : ints) {
                System.out.print(anInt + " ");
            }
            System.out.println();
        }

    }
}
