package Two_D_Arrays;

import java.util.Collection;

class Solution2482 {
    public int[][] onesMinusZeros(int[][] grid) {
        int n= grid.length;
        int o= grid[0].length;
        int[][] answer= new int[n][o];

        int[]rows= new int[n];
        int[]col= new int[o];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < o; j++) {
                if (grid[i][j]==0){
                    rows[i]--;
                    col[j]--;
                }
                else{
                    rows[i]++;
                    col[j]++;
                }
            }

        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < o; j++) {
                answer[i][j]=col[j]+rows[i];

            }

        }

        return answer;

    }
}
public class Two_D_Med_2482_Difference_Between_Ones_and_Zeros_in_Row_and_Column {
    public static void main(String[] args) {
        int[][]grid = {{0,1,1},{1,0,1},{0,0,1}};
        int [][]answer= new Solution2482().onesMinusZeros(grid);
        for (int i = 0; i < answer.length; i++) {
            for (int j = 0; j < answer[i].length; j++) {
                System.out.print(answer[i][j]+" ");
            }
            System.out.println();


        }
    }
}
