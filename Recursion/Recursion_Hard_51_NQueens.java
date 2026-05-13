package Recursion;

import java.util.ArrayList;

import java.util.List;


class Solution51 {

    public boolean isSafe(String[][] board, int row, int col, int n) {

        for(int i = 0; i < row; i++){
            if(board[i][col].equals("Q")) return false;
        }

        int i = row, j = col;
        while(i >= 0 && j >= 0){
            if(board[i][j].equals("Q")) return false;
            i--; j--;
        }

        i = row; j = col;
        while(i >= 0 && j < n){
            if(board[i][j].equals("Q")) return false;
            i--; j++;
        }

        return true;
    }

    public void nQueen(String[][] board, int row, int n, List<List<String>> result){

        if(row == n){
            List<String> temp = new ArrayList<>();
            for(int i = 0; i < n; i++){
                StringBuilder sb = new StringBuilder();
                for(int j = 0; j < n; j++){
                    sb.append(board[i][j]);
                }
                temp.add(sb.toString());
            }
            result.add(temp);
            return;
        }

        for(int col = 0; col < n; col++){
            if(isSafe(board, row, col, n)){
                board[row][col] = "Q";
                nQueen(board, row + 1, n, result);
                board[row][col] = ".";
            }
        }
    }

    public List<List<String>> solveNQueens(int n) {

        String[][] board = new String[n][n];

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j] = ".";
            }
        }

        List<List<String>> result = new ArrayList<>();
        nQueen(board, 0, n, result);

        return result;
    }
}
public class Recursion_Hard_51_NQueens {
    public static void main(String[] args) {
        List<List<String>> list= new Solution51().solveNQueens(2);
        for(List<String>i:list){
            for(String j:i) System.out.println(j+" ");
            System.out.println();
        }

    }
}


/*class Solution {

    public void solve(int row, int n, String[][] board,
                      int[] col, int[] diag1, int[] diag2,
                      List<List<String>> result) {

        if (row == n) {
            List<String> temp = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                StringBuilder sb = new StringBuilder();
                for (int j = 0; j < n; j++) {
                    sb.append(board[i][j]);
                }
                temp.add(sb.toString());
            }
            result.add(temp);
            return;
        }

        for (int c = 0; c < n; c++) {

            if (col[c] == 1 || diag1[row - c + n - 1] == 1 || diag2[row + c] == 1)
                continue;

            board[row][c] = "Q";
            col[c] = 1;
            diag1[row - c + n - 1] = 1;
            diag2[row + c] = 1;

            solve(row + 1, n, board, col, diag1, diag2, result);


            board[row][c] = ".";
            col[c] = 0;
            diag1[row - c + n - 1] = 0;
            diag2[row + c] = 0;
        }
    }

    public List<List<String>> solveNQueens(int n) {

        String[][] board = new String[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], ".");
        }

        int[] col = new int[n];
        int[] diag1 = new int[2 * n - 1];
        int[] diag2 = new int[2 * n - 1];

        List<List<String>> result = new ArrayList<>();

        solve(0, n, board, col, diag1, diag2, result);

        return result;
    }
}*/