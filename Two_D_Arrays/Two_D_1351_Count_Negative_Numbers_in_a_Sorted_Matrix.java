package Two_D_Arrays;
class Solution1351 {
    public int countNegatives(int[][] grid) {
        int neg=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                if(grid[i][j]<0) neg++;
            }
        }
        return neg;

    }
}
public class Two_D_1351_Count_Negative_Numbers_in_a_Sorted_Matrix {
    public static void main(String[] args) {
        int[][] grid = {{4,3,2,-1},{3,2,1,-1},{1,1,-1,-2},{-1,-1,-2,-3}};
        System.out.println(new Solution1351().countNegatives(grid));
    }
}
