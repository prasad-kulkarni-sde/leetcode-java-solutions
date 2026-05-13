package Binary_Search;
class Solution2643 {
    public int[] rowAndMaximumOnes(int[][] matrix) {
        int []ans= new int[2];
        for(int i=0;i<matrix.length;i++) {
            int count=0;
            for (int j = 0; j < matrix[i].length; j++) if (matrix[i][j]==1)count++;
            if(count>ans[1]){
                ans[1]=count;
                ans[0]=i;
            }
        }
        return ans;

    }
}
public class BS_2643_Row_With_Maximum_Ones {
    public static void main(String[] args) {
        int[]arr= new Solution2643().rowAndMaximumOnes(new int[][]{{0,1},{1,0}});
        for(int i:arr) System.out.print(i+" ");

    }
}
