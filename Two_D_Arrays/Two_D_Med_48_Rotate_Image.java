package Two_D_Arrays;
class Solution48 {
    public int[]reverse(int[]nums){
        int l=0,r=nums.length-1;
        while(l<r){
            int temp= nums[l];
            nums[l]=nums[r];
            nums[r]=temp;
            l++;
            r--;
        }
        return nums;
    }
    public int[][] rotate(int[][] matrix) {
        for(int i=0;i<matrix.length;i++){
            for(int j=i;j< matrix.length;j++){
                int temp= matrix[j][i];
                matrix[j][i]=matrix[i][j];
                matrix[i][j]=temp;
            }
        }
        for(int i=0;i<matrix.length;i++){
            matrix[i]=reverse(matrix[i]);
        }
        return matrix;

    }
}
public class Two_D_Med_48_Rotate_Image {
    public static void main(String[] args) {
        int[][]matrix = {{1,2,3},{4,5,6},{7,8,9}};
        int[][]arr3= new Solution48().rotate(matrix);
        for (int[] ints : arr3) {
            for (int anInt : ints) {
                System.out.print(anInt + " ");
            }
            System.out.println();
        }

    }
}
