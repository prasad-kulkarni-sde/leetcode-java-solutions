package Two_D_Arrays;

import java.util.Arrays;

class Solution2545{
    public int[][] sortTheStudents(int[][] score, int k) {
        for (int i = 0; i < score.length ; i++) {
            for (int j = 1; j < score.length; j++) {
                if (score[j][k]>score[j-1][k]){
                    int[]temp= score[j];
                    score[j]=score[j-1];
                    score[j-1]=temp;

                }
            }
        }
        return score;
    }
}
public class Two_D_Med_2545_Sort_the_Students_by_Their_Kth_Score {
    public static void main(String[] args) {
        int[][] score = {{10,6,9,1},{7,5,11,2},{4,8,3,15}};
        int[][]score2= new Solution2545().sortTheStudents(score,2);
        for (int[] ints : score2) {
            for (int j = 0; j < score2[0].length; j++) {
                System.out.print(ints[j] + " ");
            }
            System.out.println();

        }

    }
}
