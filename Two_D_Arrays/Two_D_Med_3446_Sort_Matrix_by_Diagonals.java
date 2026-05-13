package Two_D_Arrays;

import java.util.*;

class Solution3446 {
    public int[][] sortMatrix(int[][] grid) {
        int j= grid.length-1;
        int i=0;
        while(i!= (grid.length) ){
            List<Integer> list= new ArrayList<>();
            int k=i;
            int l=j;
            while((k)<grid.length && l <grid.length){
                list.add(grid[k++][l++]);
            }
            System.out.println("for this iteration, i is "+i+" and j is "+j);
            if(i>=j)list.sort(Comparator.reverseOrder());
            else Collections.sort(list);
            System.out.println(list);

            k=i;
            l=j;
            int index=0;
            while((k)<grid.length && (l) <grid.length){
                grid[k++][l++]=list.get(index++);
            }
            if (j!=0)j--;
            else i++;
        }
        return grid;


    }
}
public class Two_D_Med_3446_Sort_Matrix_by_Diagonals {
    public static void main(String[] args) {
        int[][]grid = {{1,7,3},{9,8,2},{4,5,6}};
        int[][] grid2= new Solution3446().sortMatrix(grid);
        for (int[] ints : grid2) {
            for (int j = 0; j < grid2[0].length; j++) {
                System.out.print(ints[j] + " ");
            }
            System.out.println();

        }



    }
}

/**
 *
 * class Solution {
 *     public int[][] sortMatrix(int[][] grid) {
 *         int n = grid.length;
 *
 *         // Step 1: Iterate through top row (all columns)
 *         for(int startCol = 0; startCol < n; startCol++){
 *             handleDiagonal(grid, 0, startCol);
 *         }
 *
 *         // Step 2: Iterate through first column (starting from row 1)
 *         for(int startRow = 1; startRow < n; startRow++){
 *             handleDiagonal(grid, startRow, 0);
 *         }
 *
 *         return grid;
 *     }
 *
 *     private void handleDiagonal(int[][] grid, int i, int j){
 *         List<Integer> list = new ArrayList<>();
 *         int n = grid.length;
 *         int r = i, c = j;
 *
 *         // Collect the diagonal
 *         while(r < n && c < n){
 *             list.add(grid[r++][c++]);
 *         }
 *
 *         // Sort condition based on diagonal starting points
 *         if(i >= j) list.sort(Comparator.reverseOrder());
 *         else Collections.sort(list);
 *
 *         // Put back sorted values
 *         r = i; c = j;
 *         int idx = 0;
 *         while(r < n && c < n){
 *             grid[r++][c++] = list.get(idx++);
 *         }
 *     }
 * }*/ ///Optimized Code