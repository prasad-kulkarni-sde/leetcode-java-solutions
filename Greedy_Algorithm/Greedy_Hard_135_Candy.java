package Greedy_Algorithm;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

class Solution135 {
    public int candy(int[] ratings) {
        int i=1,sum=1,n= ratings.length,peak=0,down=0;
         while (i<n){
             if (ratings[i]==ratings[i-1]){
                 sum++;
                 i++;

             }
              peak=1;
             while(i<n && ratings[i]>ratings[i-1]){
                 peak+=1;
                 sum+=peak;
                 i++;
             }
              down=1;
             while (i<n && ratings[i]<ratings[i-1]){

                 sum+=down;
                 i++;
                 down++;
             }
             if (down>peak) sum+=down-peak;

         }
         return sum;
    }
}
public class Greedy_Hard_135_Candy {
    public static void main(String[] args) {
        int[]ratings = {29,51,87,87,72,12};
        System.out.println(new Solution135().candy(ratings));

    }
}

/**brute soln
 *
 * class Solution135 {
 *     public int candy(int[] ratings) {
 *         int n= ratings.length,sum=0;
 *         int[]left= new int[n];
 *         int[]right= new int[n];
 *         left[0]=1;
 *         right[n-1]=1;
 *
 *         for(int i=1;i<n;i++){
 *
 *             if(ratings[i]>ratings[i-1]) left[i]= left[i-1]+1;
 *             else left[i]=1;
 *
 *         }
 *
 *         for(int i=n-2;i>=0;i--){
 *
 *             if(ratings[i]>ratings[i+1]) right[i]= right[i+1]+1;
 *             else right[i]=1;
 *         }
 *
 *         for(int i=0;i<n;i++)sum+=Math.max(left[i],right[i]);
 *
 *
 *
 *
 *         return sum;
 *     }
 * }*/