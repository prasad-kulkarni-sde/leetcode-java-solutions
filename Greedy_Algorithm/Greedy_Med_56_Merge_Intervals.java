package Greedy_Algorithm;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Solution56 {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,
                Comparator.comparingInt((int[] a) -> a[0])
                        .thenComparingInt(a -> a[1])
        );

        int n=intervals.length;
        int inter=intervals[0][0],intra=intervals[0][1];
        for (int[] ints : intervals) {
            for (int anInt : ints) {
                System.out.print(anInt + " ");

            }
            System.out.print(", ");
        }
        System.out.println();

        List<List<Integer>> list= new ArrayList<>();
        for(int i=0;i<n;i++){
            intra=Math.max(intra,intervals[i][1]);
            inter=Math.min(inter,intervals[i][0]);
            if(i!=n-1 && intra>=intervals[i+1][0]){
                inter= intervals[i][0];

            }
            else{
                if(inter==Integer.MAX_VALUE)inter=intervals[i][0];

                List<Integer>list1= new ArrayList<>();
                list1.add(inter);
                list1.add(intra);
                list.add(list1);
                inter=Integer.MAX_VALUE;
            }

        }

        int[][]arr2= new int[list.size()][2];

        for(int i=0;i<arr2.length;i++){
            arr2[i][0]=list.get(i).get(0);
            arr2[i][1]=list.get(i).get(1);
        }
        return arr2;


    }
}
public class Greedy_Med_56_Merge_Intervals {
    public static void main(String[] args) {
        int[][]intervals = {{2,3},{2,2},{3,3},{1,3},{5,7},{2,2},{4,6}};

        int[][]arr2=new Solution56().merge(intervals);
        for (int[] ints : arr2) {
            for (int anInt : ints) {
                System.out.print(anInt + " ");

            }
            System.out.println();
        }


    }
}
