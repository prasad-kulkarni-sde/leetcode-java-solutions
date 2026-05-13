package Two_D_Arrays;
// chatgpt
class Solution498 {
    public int[] findDiagonalOrder(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[] result = new int[m * n];

        int r = 0, c = 0;

        for (int i = 0; i < m * n; i++) {
            result[i] = mat[r][c];

            if ((r + c) % 2 == 0) {
                if (c == n - 1) r++;
                else if (r == 0) c++;
                else {
                    r--;
                    c++;
                }
            }
            else {
                if (r == m - 1) c++;
                else if (c == 0) r++;
                else {
                    r++;
                    c--;
                }
            }
        }
        return result;
    }
}

public class Two_D_Med_498_Diagonal_Traverse {
    public static void main(String[] args) {
        int[][]mat = {{1,2},{3,4}};
        int[]arr= new Solution498().findDiagonalOrder(mat);
        for(int i:arr) System.out.print(i+" ");

    }
}
