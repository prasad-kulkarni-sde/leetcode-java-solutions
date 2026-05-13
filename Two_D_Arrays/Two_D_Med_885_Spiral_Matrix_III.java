package Two_D_Arrays;

class Solution885 {

    public int[][] spiralMatrixIII(int rows, int cols, int rStart, int cStart) {
        int[][] dir = new int[][] { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };
        int[][] traversed = new int[rows * cols][2];
        int idx = 0;


        for (int step = 1, direction = 0; idx < rows * cols;) {

            for (int i = 0; i < 2; ++i) {
                for (int j = 0; j < step; ++j) {

                    if (rStart >= 0 && rStart < rows && cStart >= 0 && cStart < cols){
                        traversed[idx][0] = rStart;
                        traversed[idx][1] = cStart;
                        ++idx;
                    }
                    rStart += dir[direction][0];
                    cStart += dir[direction][1];
                }
                direction = (direction + 1) % 4;
            }
            ++step;
        }
        return traversed;
    }
}
public class Two_D_Med_885_Spiral_Matrix_III {
    public static void main(String[] args) {
        int row=5,cols=6,rStart=1,cStart=4;
        int[][]arr=new Solution885().spiralMatrixIII(row,cols,rStart,cStart);
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(arr[i][j]);
            }
            System.out.print(" ");

        }

    }
}
