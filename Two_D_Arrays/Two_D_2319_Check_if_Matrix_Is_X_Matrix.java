package Two_D_Arrays;
class Solution2319 {
    public boolean checkXMatrix(int[][] grid) {
        int n= grid.length;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i==j && grid[i][j]==0){
                    return false;
                }
                else if(i+j==n-1 && grid[i][j]==0){
                    return false;
                }
                else if(i!=j && i+j!=n-1 && grid[i][j]!=0){
                    return false;
                }
            }
        }
        return true;

    }
}
public class Two_D_2319_Check_if_Matrix_Is_X_Matrix {
    public static void main(String[] args) {
        int[][]grid = {{2,0,0,1},{0,3,1,0},{0,5,2,0},{4,0,0,2}};
        System.out.println(new Solution2319().checkXMatrix(grid));

    }
}
