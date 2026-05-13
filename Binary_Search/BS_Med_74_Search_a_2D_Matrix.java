package Binary_Search;
class Solution74 {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row=0,col= matrix[0].length-1;
        while(row< matrix.length&&col>=0){
            if (matrix[row][col]==target)return true;
            else if(matrix[row][col]<target)row++;
            else col--;
        }
        return false;

    }
}
public class BS_Med_74_Search_a_2D_Matrix {
    public static void main(String[] args) {
        int[][]matrix = {{1,3,5,7},{10,11,16,20},{23,30,34,60}};
        System.out.println(new Solution74().searchMatrix(matrix,20));


    }
}

/*better approach
*
* class Solution74 {
    public boolean searchMatrix(int[][] matrix, int target) {
        for(int i=0;i<matrix.length;i++){
            int low=0, high=matrix[i].length-1;
            while(low<=high){
                int med=(low+high)/2;
                if(matrix[i][med]==target)return true;
                else if(matrix[i][med]<target)low=med+1;
                else high=med-1;
            }
        }
        return false;

    }
}*/
