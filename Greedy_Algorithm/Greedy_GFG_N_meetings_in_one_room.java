package Greedy_Algorithm;

import java.util.Arrays;
import java.util.Comparator;

class Solution_gfg1 {

    public int maxMeetings(int start[], int end[]) {
        int[][]arr2= new int[start.length][2];

        for (int i = 0; i < arr2.length; i++) {
            arr2[i][0]=start[i];
            arr2[i][1]=end[i];
        }
        Arrays.sort(arr2, Comparator.comparingInt(a -> a[1]));
        int end1=arr2[0][1],count=1;
        for (int i = 1; i < arr2.length; i++) {
            if (arr2[i][0]>end1){
                count++;
                end1=arr2[i][1];
            }
        }
        return count;
    }
}

public class Greedy_GFG_N_meetings_in_one_room {
    public static void main(String[] args) {
        int[]start= {7,8,14};
        int[]end= {30,26,28};
        System.out.println(new Solution_gfg1().maxMeetings(start,end));

    }
}
