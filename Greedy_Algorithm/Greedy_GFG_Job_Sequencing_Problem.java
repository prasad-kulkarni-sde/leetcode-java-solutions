package Greedy_Algorithm;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;


class Solution_gfg2 {
    public ArrayList<Integer> jobSequencing(int[] deadline, int[] profit) {
        int max=0;
        int[][]arr2= new int[deadline.length][2];
        for (int i = 0; i < arr2.length; i++) {
            arr2[i][0]=deadline[i];
            arr2[i][1]=profit[i];
            max=Math.max(max,deadline[i]);
        }
        Arrays.sort(arr2,(a,b)-> Integer.compare(b[1],a[1]));
        int[]arr= new int[max+1];
        int sum=0,job=0;
        for(int i=0;i<deadline.length;i++){
            int dead=arr2[i][0],pro=arr2[i][1];
            for (int j = dead; j >0 ; j--) {
                if (arr[dead]==0){
                    arr[dead]=pro;
                    sum+= pro;
                    job++;
                    break;
                }

            }

        }



        ArrayList<Integer>list= new ArrayList<>();
        list.add(job);
        list.add(sum);
        return list;

    }

}
public class Greedy_GFG_Job_Sequencing_Problem {
    public static void main(String[] args) {
        int[]deadline = {4, 1, 1, 1}, profit = {20, 10, 40, 30};
        System.out.println(new Solution_gfg2().jobSequencing(deadline,profit));

    }
}
