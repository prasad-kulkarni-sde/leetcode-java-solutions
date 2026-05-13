package Two_D_Arrays;
class Solution807 {
    public int maxIncreaseKeepingSkyline(int[][] grid) {
        int count=0;
        int r=0,c=0;
        while(r!= grid.length && c!=grid.length){
            int max_row=0,max_col=0;
            for(int i=0;i<grid.length;i++){
                max_row=Math.max(max_row,grid[r][i]);
            }
            for(int i=0;i<grid.length;i++){
                max_col=Math.max(max_col,grid[i][c]);
            }
            count+= Math.min(max_row,max_col)- grid[r][c];
            if(c!= grid.length-1)c++;
            else{
                c=0;
                r++;
            }

        }
        return count;

    }
}
public class Two_D_Med_807_Max_Increase_to_Keep_City_Skyline {
    public static void main(String[] args) {
        int[][]grid = {{3,0,8,4},{2,4,5,7},{9,2,6,3},{0,3,1,0}};
        System.out.println(new Solution807().maxIncreaseKeepingSkyline(grid));

    }
}


/**class Solution {
 public int maxIncreaseKeepingSkyline(int[][] grid) {
 int n = grid.length;

 int[] rowMax = new int[n];
 int[] colMax = new int[n];


 for(int i = 0; i < n; i++){
 for(int j = 0; j < n; j++){
 rowMax[i] = Math.max(rowMax[i], grid[i][j]);
 colMax[j] = Math.max(colMax[j], grid[i][j]);
 }
 }

 int answer = 0;

 for(int i = 0; i < n; i++){
 for(int j = 0; j < n; j++){
 answer += Math.min(rowMax[i], colMax[j]) - grid[i][j];
 }
 }

 return answer;
 }
 }
 */