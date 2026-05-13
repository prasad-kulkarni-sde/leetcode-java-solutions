package Greedy_Algorithm;

import java.util.*;

class Solution2406 {
    public int minGroups(int[][] intervals) {
        int count=0,max=0,i=0,j=0,n=intervals.length;
        int[]arr= new int[intervals.length];
        int[]dep= new int[intervals.length];
        for( i=0;i<intervals.length;i++){
            arr[i]=intervals[i][0];
            dep[i]=intervals[i][1];
        }
        Arrays.sort(arr);Arrays.sort(dep);
        i=0;
        while(i<n){
            if(arr[i]<=dep[j]){
                count++;
                i++;
            }
            else{
                count--;
                j++;
            }
            max=Math.max(max,count);
        }
        return max;

    }
}
public class Greedy_Med_2406_Divide_Intervals_Into_Minimum_Number_of_Groups {
    public static void main(String[] args) {
         int[][]intervals = {{1,3},{5,6},{8,10},{11,13}};
        System.out.println(new Solution2406().minGroups(intervals));

    }
}
