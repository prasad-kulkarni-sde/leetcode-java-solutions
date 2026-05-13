package Two_D_Arrays;

import java.util.HashSet;
import java.util.Set;

class Solution2711 {
    public int[][] differenceOfDistinctValues(int[][] grid) {
        final int m = grid.length;
        final int n = grid[0].length;
        int[][] ans = new int[m][n];

        for (int i = 0; i < m; ++i)
            fillInDiagonal(grid, i, 0, ans);

        for (int j = 1; j < n; ++j)
            fillInDiagonal(grid, 0, j, ans);

        return ans;
    }

    private void fillInDiagonal(int[][] grid, int i, int j, int[][] ans) {
        Set<Integer> topLeft = new HashSet<>();
        Set<Integer> bottomRight = new HashSet<>();

        while (i < grid.length && j < grid[0].length) {
            ans[i][j] = topLeft.size();
            topLeft.add(grid[i++][j++]);
        }

        --i;
        --j;

        while (i >= 0 && j >= 0) {
            ans[i][j] = Math.abs(ans[i][j] - bottomRight.size());
            bottomRight.add(grid[i--][j--]);
        }
    }
}
public class Two_D_Med_2711_Difference_of_Number_of_Distinct_Values_on_Diagonals {
    public static void main(String[] args) {
        int[][]grid = {{1,2,3},{3,1,5},{3,2,1}};
        int[][]grid2= new Solution2711().differenceOfDistinctValues(grid);
        for (int i = 0; i < grid2.length; i++) {
            for (int j = 0; j < grid2[0].length; j++) {
                System.out.print(grid[i][j]);
            }
            System.out.println();

        }
    }
}

/**
 *
 * class Solution {
 *     public int[][] differenceOfDistinctValues(int[][] grid) {
 *         int i=0,j=0,m=grid.length,n=grid[0].length,s=0;
 *         int[][]mat=new int[m][n];
 *         while(i<m && j<n){
 *             Set<Integer>set= new HashSet<>();
 *             Set<Integer>map= new HashSet<>();
 *             s=j-1;
 *
 *             for(int k=i-1;k>=0 && s>=0;k--){  // top-left
 *                 set.add(grid[k][s--]);
 *             }
 *             s=j+1;
 *             for(int k=i+1;k<m && s<n;k++){  // top-left
 *                 map.add(grid[k][s++]);
 *             }
 *             mat[i][j]= Math.abs(map.size()-set.size());
 *
 *
 *             if(j<n-1)j++;
 *             else{
 *                 j=0;
 *                 i++;
 *             }
 *         }
 *         return mat;
 *
 *     }
 * }*/ ///MY CODE