package Arrays;/* In this problem we needed to see if we add int extra candies in each element in array, will it be equal to or greater than greatest
*  element in array? return true if it is greatest or equal, else return false in array for each element
* I did it on my own : )*/

import java.util.ArrayList;
import java.util.List;

class Solution1431 {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int highest=0;
        List<Boolean> result= new ArrayList<>();
        for(int i: candies){
            if(i>highest){
                highest=i;
            }
        }
        for(int i: candies){
            if( (i + extraCandies) >= highest){
                result.add(true);
            }
            else{
                result.add(false);
            }
        }
        return result;
    }
}
public class Array_Prob_1431_Kids_With_the_Greatest_Number_of_Candies {
    public static void main(String[] args) {
       int []candies= {5,4,3,2,1,0};
       Solution1431 sol= new Solution1431();
        List<Boolean> abc= sol.kidsWithCandies(candies,2);
        for(boolean i: abc){
            System.out.print(i+" ");
        }

    }
}
