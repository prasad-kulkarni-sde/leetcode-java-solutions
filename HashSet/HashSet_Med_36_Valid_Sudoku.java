package HashSet;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

class Solution36 {
    public boolean isValidSudoku(String[][] board) {
        for(int i=0;i<board.length;i++){
            Set<String>set=new HashSet<>();
            Set<String>set1=new HashSet<>();
            for(int j=0;j<board.length;j++){
                String ch= board[i][j];
                if(set.contains(ch) && !Objects.equals(ch, "."))return false;
                else set.add(ch);
            }
            for (String[] strings : board) {
                String ch = strings[i];
                if (set1.contains(ch) && !Objects.equals(ch, ".")) return false;
                else set1.add(ch);
            }
        }
        int k=0,count=0,limit=0,ampl=0;
        for(int i=0;i<board.length;i++){
            Set<String> set=new HashSet<>();
            for(int j=1;j<=9 ;j++){
                if(set.contains(board[k][((j-1)%3)+ampl]) && !Objects.equals(board[k][((j - 1) % 3)+ampl], ".")){
                    return false;
                }
                else set.add(board[k][((j-1)%3)+ampl]);
                if(j%3==0)k++;
                count++;
            }
            ampl+=3;

            if(count<27){
                k=3*limit;
            }
            else {
                limit++;
                count=0;
                ampl=0;
            }
        }
        return true;

    }
}
public class HashSet_Med_36_Valid_Sudoku {
    public static void main(String[] args) {
        String[][] board={{".",".",".",".",".",".","5",".","."},{".",".",".",".",".",".",".",".","."},{".",".",".",".",".",".",".",".","."},{"9","3",".",".","2",".","4",".","."},{".",".","7",".",".",".","3",".","."},{".",".",".",".",".",".",".",".","."},{".",".",".","3","4",".",".",".","."},{".",".",".",".",".","3",".",".","."},{".",".",".",".",".","5","2",".","."}};
        System.out.println(new Solution36().isValidSudoku(board));

    }
}
  ///  optimized solution
/**
 class Solution {
 public boolean isValidSudoku(char[][] board) {

 boolean[][] rows = new boolean[9][9];
 boolean[][] cols = new boolean[9][9];
 boolean[][] boxes = new boolean[9][9];

 for (int r = 0; r < 9; r++) {
 for (int c = 0; c < 9; c++) {

 char ch = board[r][c];
 if (ch == '.') continue;

 int num = ch - '1';  // map '1'→0, '2'→1 ... '9'→8
 int boxIndex = (r / 3) * 3 + (c / 3); // box id 0-8

 // Check row, column, and box
 if (rows[r][num] || cols[c][num] || boxes[boxIndex][num])
 return false;

 // Mark presence
 rows[r][num] = cols[c][num] = boxes[boxIndex][num] = true;
 }
 }
 return true;
 }
 }
 */