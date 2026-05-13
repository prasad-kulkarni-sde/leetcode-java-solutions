package Recursion;

import java.util.Objects;

class Solution37 {
    public boolean isValid(String[][]board,int row,int col,String c){
        for (int i = 0; i <9 ; i++) {
            if (Objects.equals(board[i][col], c))return false;
            if (Objects.equals(board[row][i], c))return false;
            if (Objects.equals(board[3 * (row / 3) + (i / 3)][3 * (col / 3) + (i % 3)], c))return false;
            
        }
        return true;
    }
    public boolean solve(String[][]board){
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[i].length;j++){
                if(board[i][j].equals(".")){
                    for(char c='1';c<='9';c++){
                        if(isValid(board,i,j,String.valueOf(c))){
                            board[i][j]= String.valueOf(c);
                            if (solve(board))return true;
                            else  board[i][j]=".";
                        }
                    }
                    return false;
                }

            }
        }
        return true;
    }
    public void solveSudoku(String[][] board) {
        solve(board);

    }
}
public class Recursion_Hard_37_Sudoku_Solver {
    public static void main(String[] args) {
        String[][]board = {{"5","3",".",".","7",".",".",".","."},{"6",".",".","1","9","5",".",".","."},{".","9","8",".",".",".",".","6","."},{"8",".",".",".","6",".",".",".","3"},{"4",".",".","8",".","3",".",".","1"},{"7",".",".",".","2",".",".",".","6"},{".","6",".",".",".",".","2","8","."},{".",".",".","4","1","9",".",".","5"},{".",".",".",".","8",".",".","7","9"}};

        new Solution37().solveSudoku(board);
        for (String[]i:board) {
            for(String j:i) System.out.print(j+" ");
            System.out.println();

        }


    }
}
