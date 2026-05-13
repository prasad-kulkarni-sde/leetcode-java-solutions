package Binary_Search;
class Solution1901 {
    public int findMax(int[][]mat,int n,int m,int col){
        int maxValue=-1;
        int index=-1;
        for(int i=0;i<n;i++){
            if(mat[i][col]>maxValue){
                maxValue=mat[i][col];
                index=i;
            }
        }
        return index;
    }
    public int[] findPeakGrid(int[][] mat) {
        int low=0,n=mat.length,m=mat[0].length,high=m-1;
        while(true){
            int mid= (low+high)/2;
            int maxRow= findMax(mat,n,m,mid);
            int left= mid-1 >=0 ? mat[maxRow][mid-1] : -1;
            int right = mid+1 < m ? mat[maxRow][mid+1] : -1;

            if(mat[maxRow][mid]>left && mat[maxRow][mid] >right){
                return new int[]{maxRow,mid};
            }
            else if(mat[maxRow][mid]<left){
                high=mid-1;
            }
            else low=mid+1;

        }


    }
}
public class BS_Med_1901_Find_a_Peak_Element_II {
    public static void main(String[] args) {
        int[]arr= new Solution1901().findPeakGrid(new int[][]{{1,4},{3,2}});
        for(int i:arr) System.out.print(i+" ");

    }
}
