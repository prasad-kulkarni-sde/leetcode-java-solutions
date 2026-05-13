package Binary_Search;

class Solution_gfg_5 {
    public int rowWithMax1s(int[][] matrix) {
        int answer=0, itr=-1;
        for(int i=0;i<matrix.length;i++){
            int low=0,high=matrix[i].length-1;
            int count=0;
            while(low<=high){
                int mid= (low+high)/2;
                if(matrix[i][mid]==0)low=mid+1;
                else{
                    high=mid-1;
                    count= matrix[i].length-mid;
                }
            }
            if(count>answer){
                answer=count;
                itr=i;
            }

        }
        return itr;

    }
}


public class BS_GFG_Row_with_max_1s {
    public static void main(String[] args) {
        System.out.println(new Solution_gfg_5().rowWithMax1s(new int[][]{{0,0}, {1,1}}));

    }
}
