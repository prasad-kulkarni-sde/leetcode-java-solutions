package Arrays;/*I needed to return an array mentioning how many elements are smaller than nums[i] element, did it on my own, though could've been
*  better */

class Solution1365 {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] answer= new int[nums.length];
        for(int i=0; i<nums.length;i++){
            int count=0;
            for(int j=0; j<nums.length;j++){
                if(i!=j && nums[i]>nums[j]){
                    count++;
                }
            }
            answer[i]=count;
        }
        return answer;
    }
}

public class Array_Prob_1365_How_Many_Numbers_Are_Smaller_Than_the_Current_Number {
    public static void main(String[] args) {
        int[] nums = {8,1,2,2,3};
        Solution1365 sol= new Solution1365();
        int []arr= sol.smallerNumbersThanCurrent(nums);
        for(int i: arr){
            System.out.print(i+" ");
        }
    }
}
