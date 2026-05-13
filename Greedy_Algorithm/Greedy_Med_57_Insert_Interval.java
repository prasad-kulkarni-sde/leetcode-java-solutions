package Greedy_Algorithm;

import java.util.ArrayList;
import java.util.List;

class Solution57 {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        List<int[]> res = new ArrayList<>();
        int i = 0, n = intervals.length;

        while (i < n && intervals[i][1] < newInterval[0]) {
            res.add(intervals[i]);
            i++;
        }

        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        res.add(newInterval);

        while (i < n) {
            res.add(intervals[i]);
            i++;
        }

        return res.toArray(new int[res.size()][2]);
    }
}

public class Greedy_Med_57_Insert_Interval {
    public static void main(String[] args) {
        int[][]intervals = {{1,2},{3,5},{6,7},{8,10},{12,16}};
        int[] newInterval = {4,8};
        int[][]arr2= new Solution57().insert(intervals,newInterval);
        for (int[] ints : arr2) {
            for (int anInt : ints) {
                System.out.print(anInt + " ");
            }
            System.out.println();

        }

    }
}

/**my soln
 *
 *
 * class Solution {
 *     public int[][] insert(int[][] intervals, int[] newInterval) {
 *         if(intervals.length==0)return new int[][]{newInterval};
 *         List<List<Integer>> list= new ArrayList<>();
 *         boolean link=true;int limit=0, head=0;
 *         for(int i=0;i<intervals.length;i++){
 *             if(link && (newInterval[0]<=intervals[i][1] && (newInterval[1]>=intervals[i][0] || (limit==1 && newInterval[1]>=head)) )){
 *                 if(newInterval[1]<intervals[i][0] || (i==intervals.length-1 || (i<intervals.length-1 && newInterval[1]<intervals[i+1][0]))){
 *                     List<Integer>list1= new ArrayList<>();
 *                     if(limit==0)list1.add(Math.min(intervals[i][0],newInterval[0]));
 *                     else{
 *                         list1.add(Math.min(head,newInterval[0]));
 *                         limit=0;
 *                     }
 *                     link=false;
 *                     list1.add(Math.max(intervals[i][1],newInterval[1]));
 *                     list.add(list1);
 *
 *                 }
 *                 else{
 *                        if(limit==0){
 *                         limit=1;
 *                         head= intervals[i][0];
 *                        }
 *                 }
 *
 *             }
 *             else{
 *                 List<Integer>list1= new ArrayList<>();
 *                 list1.add(intervals[i][0]);
 *                 list1.add(intervals[i][1]);
 *                 list.add(list1);
 *
 *             }
 *         }
 *         if(link){
 *             List<Integer>list1= new ArrayList<>();
 *             list1.add(newInterval[0]);
 *             list1.add(newInterval[1]);
 *             list.add(list1);
 *         }
 *
 *         int[][]arr2= new int[list.size()][2];
 *         for(int i=0;i<arr2.length;i++){
 *             arr2[i][0]=list.get(i).get(0);
 *             arr2[i][1]=list.get(i).get(1);
 *         }
 *         Arrays.sort(arr2, Comparator.comparingInt(a -> a[1]));
 *         return arr2;
 *
 *     }
 * }*/