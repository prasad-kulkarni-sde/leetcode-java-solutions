package Two_D_Arrays;
class Solution_GFG_01 {
    public int celebrity(int[][] mat) {
        int top=0,n=mat.length,down=n-1;

        while(top<down){
            if(mat[top][down]==1)top++;
            else if (mat[down][top]==1)down--;
            else{
                top++;
                down--;

            }
        }
        if(top>down)return -1;
        else{
            for(int i=0;i<n;i++){
                if(i==top)continue;
                else if(mat[top][i]!=0 || mat[i][top]!=1)return -1;
            }

        }
        return top;
    }
}
public class GFG_The_Celebrity_Problem {
    public static void main(String[] args) {
        System.out.println(new Solution_GFG_01().celebrity(new int[][]{{0,1,0},{1,1,0},{0,1,1}}));

    }
}
