package Two_D_Arrays;
class Solution289 {
    public void gameOfLife(int[][] board) {
        int m= board.length;
        int n= board[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                int live=0;
                if(j+1<=n-1){  //right
                    if(board[i][j+1]==1 || board[i][j+1]==-1) live++;
                }
                if(j-1>=0){  //left
                    if(board[i][j-1]==1 || board[i][j-1]==-1) live++;

                }
                if(i+1<=m-1){ //bottom
                    if(board[i+1][j]==1 || board[i+1][j]==-1) live++;

                }
                if(i-1>=0){ //top
                    if(board[i-1][j]==1 || board[i-1][j]==-1) live++;

                }
                if(i-1>=0 && j-1>=0){  // top-left
                    if(board[i-1][j-1]==1 || board[i-1][j-1]==-1) live++;

                }
                if(i+1<m && j+1<n){ //bottom-right
                    if(board[i+1][j+1]==1 || board[i+1][j+1]==-1) live++;

                }
                if(i-1>=0 && j+1<n){ //top-right
                    if(board[i-1][j+1]==1 || board[i-1][j+1]==-1) live++;

                }
                if(i+1<m && j-1>=0){ // bottom-right
                    if(board[i+1][j-1]==1 || board[i+1][j-1]==-1) live++;

                }

                if(board[i][j]==1){
                    if(live<2){
                        board[i][j]=-1;
                        System.out.println("i changed the board to "+-1+" at iteration +"+j+" of iteration "+i+" as live nodes were "+live);
                    }
                    else if(live==2||live==3){
                        board[i][j]=1;
                        System.out.println("i kept the board to "+1+" at iteration +"+j+" of iteration "+i+" as live nodes were "+live);
                    }
                    else if(live>3){
                        board[i][j]=-1;
                        System.out.println("i changed the board to "+-1+" at iteration +"+j+" of iteration "+i+" as live nodes were "+live);
                    }
                }
                else if(board[i][j]==0){
                    if(live==3)board[i][j]=-2;
                    System.out.println("i changed the board to "+-2+" at iteration +"+j+" of iteration "+i+" as live nodes were "+live);
                }
            }
        }

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print(board[i][j]+" ");
                if(board[i][j]==-1)board[i][j]=0;
                else if(board[i][j]==-2)board[i][j]=1;
            }
            System.out.println();
        }

    }
}
public class Two_D_Med_289_Game_of_Life {
    public static void main(String[] args) {
        int[][]arr={{1,1},{1,0}};
        new Solution289().gameOfLife(arr);

    }
}
