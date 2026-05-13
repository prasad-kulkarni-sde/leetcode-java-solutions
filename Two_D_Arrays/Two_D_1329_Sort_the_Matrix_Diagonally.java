package Two_D_Arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution1329 {
    public int[][] diagonalSort(int[][] mat) {
        int i=0,j=0;
        int n= mat.length;
        int m= mat[0].length;
        while(i<n && j<m){
            List<Integer> list= new ArrayList<>();
            int p=i,s=j;
            for(int k=0;k<n && p<n && s<m;k++){
                list.add(mat[p++][s++]);
            }
            Collections.sort(list);
            p=i;s=j;
            for(int k=0;k<n && p<n && s<m;k++){
                mat[p++][s++]=list.get(k);
            }
            if(j<m-1)j++;
            else{
                j=0;
                i++;
            }
        }
        return mat;

    }
}
public class Two_D_1329_Sort_the_Matrix_Diagonally {
    public static void main(String[] args) {
        int[][] mat = {{3, 3, 1, 1}, {2, 2, 1, 2}, {1, 1, 1, 2}};
        int[][]mat2= new Solution1329().diagonalSort(mat);
        for (int[] ints : mat2) {
            for (int anInt : ints) {
                System.out.print(anInt + " ");
            }
            System.out.println();

        }
    }
}


/** optimized solution
 *
 * class Solution {
 public int[][] diagonalSort(int[][] mat) {
 int n = mat.length;
 int m = mat[0].length;


 for(int startCol = 0; startCol < m; startCol++){
 sortDiagonal(mat, 0, startCol);
 }


 for(int startRow = 1; startRow < n; startRow++){
 sortDiagonal(mat, startRow, 0);
 }

 return mat;
 }

 private void sortDiagonal(int[][] mat, int i, int j){
 List<Integer> list = new ArrayList<>();
 int n = mat.length, m = mat[0].length;
 int r = i, c = j;


 while(r < n && c < m){
 list.add(mat[r++][c++]);
 }

 Collections.sort(list);


 r = i; c = j;
 int idx = 0;
 while(r < n && c < m){
 mat[r++][c++] = list.get(idx++);
 }
 }
 }
 */