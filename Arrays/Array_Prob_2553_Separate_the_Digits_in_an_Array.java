package Arrays;

import java.util.ArrayList;
import java.util.List;

/*Given an array of positive integers nums, return an array answer that consists of the digits of each integer in nums after separating them in the same order they appear in nums.

To separate the digits of an integer is to get all the digits it has in the same order.

For example, for the integer 10921, the separation of its digits is [1,0,9,2,1].

Did it using solution in the description : (*/

class Solution2553 {
    static int getLength(int[] nums) {
        int len = 0;

        for(int x : nums) {
            if(x <= 9)          len +=  1;
            else if(x <= 99)    len +=  2;
            else if(x <= 999)   len +=  3;
            else if(x <= 9999)  len +=  4;
            else if(x <= 99999) len +=  5;
            else                len +=  6;
        }
        return len;
    }
    public int[] separateDigits(int[] nums) {

        int[] list= new int[getLength(nums)];
        int n= list.length-1;
        for(int i=nums.length-1;i>=0;i--){
            if(nums[i]<=9){
                list[n--]=nums[i];
            }
            else{
                int p= nums[i];

                while(p>0){
                    int s= p%10;
                    list[n--]=s;
                    p/=10;
                }
            }
        }

        return list;


    }
}
public class Array_Prob_2553_Separate_the_Digits_in_an_Array {
    public static void main(String[] args) {
         int []nums = {13,25,83,77};
         Solution2553 sol= new Solution2553();
        int [] arr2= sol.separateDigits(nums);
        for(int i: arr2){
            System.out.print(i+" ");
        }

    }
}



/*My approach
*
* class Solution2553 {
    public int[] separateDigits(int[] nums) {
        List<Integer> list= new ArrayList<>();
        int index=0;
        for(int i=nums.length-1;i>=0;i--){
            if(nums[i]<=9){
                list.add(nums[i]);
            }
            else{
                int p= nums[i];

                while(p>0){
                    int s= p%10;
                    list.add(s);
                    p/=10;
                }
            }
        }
        list=list.reversed();
        return list.stream().mapToInt(i -> i).toArray();

    }
}*/