package Two_D_Arrays;
class Solution419 {
    public int countBattleships(char[][] board) {
        int count=0;
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(board[i][j]=='X'){
                    if(i-1>=0 && board[i-1][j]!='X'){
                        if(j-1>=0 && board[i][j-1]!='X')count++;
                        else if(j-1<0)count++;
                    }
                    else if(i-1<0){
                        if(j-1<0)count++;
                        else if(j-1>=0 && board[i][j-1]!='X')count++;
                    }
                }
            }
        }
        return count;

    }
}
public class Two_D_Med_419_Battleships_in_a_Board {
    public static void main(String[] args) {
        char[][] board= {{'.','.'},{'X','X'}};
        System.out.println(new Solution419().countBattleships(board));

    }
}
