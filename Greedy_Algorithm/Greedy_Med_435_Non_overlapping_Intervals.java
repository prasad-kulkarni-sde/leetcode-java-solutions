package Greedy_Algorithm;

import java.util.Comparator;
import java.util.Arrays;
class Solution435 {
    public int eraseOverlapIntervals(int[][] intervals) {

        Arrays.sort(intervals, Comparator.comparingInt(a -> a[1]));
        int end1=intervals[0][1],count=1;
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0]>=end1){
                count++;
                end1=intervals[i][1];
            }
        }
        return intervals.length- count;
    }
}
public class Greedy_Med_435_Non_overlapping_Intervals {
    public static void main(String[] args) {
       int[][]intervals = {{1,2},{2,3},{3,4},{1,3}};
        System.out.println(new Solution435().eraseOverlapIntervals(intervals));
    }
}
