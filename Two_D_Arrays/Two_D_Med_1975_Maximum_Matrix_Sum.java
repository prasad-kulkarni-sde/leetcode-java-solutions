package Two_D_Arrays;

class Solution1975 {
    public long maxMatrixSum(int[][] matrix) {
        long sum=0;
        int neg=0,smallest=Math.abs(matrix[0][0]);
        for (int[] ints : matrix) {
            for (int j = 0; j < matrix.length; j++) {
                if (ints[j] < 0) neg++;
                sum += Math.abs(ints[j]);
                if (Math.abs(ints[j]) < smallest) smallest = Math.abs(ints[j]);
            }
        }

        if(neg%2==0)return sum;
        else sum-= (2L *smallest);

        return sum;

    }
}
public class Two_D_Med_1975_Maximum_Matrix_Sum {
    public static void main(String[] args) {
        int[][]matrix={{2,9,3},{5,4,-4},{1,7,1}};
        System.out.println(new Solution1975().maxMatrixSum(matrix));


    }
}
