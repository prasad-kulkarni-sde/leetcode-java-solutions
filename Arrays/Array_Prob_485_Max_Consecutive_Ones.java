package Arrays;/* question was to count the max consecutive number of 1's appearing on the array, done after watching striver's vid, would've done
*  without that as well*/

class Solution485 {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count=0;
        int max=0;
        for(int i: nums){
            if(i!=1){
                count=0;
            }
            else{count++;}
            if(count>=max){
                max=count;
            }
        }
        return max;

    }
}
public class Array_Prob_485_Max_Consecutive_Ones {
    public static void main(String[] args) {
        int [] nums= {1,0,2,5,1,1,1,0,6,1,1};
        Solution485 sol= new Solution485();
        int mnax= sol.findMaxConsecutiveOnes(nums);
        System.out.println(mnax);
    }
}
