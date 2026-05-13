package Arrays;/* Problem was to move zeroes to end indexes, did it on my own*/

class Solution283 {
    public void moveZeroes(int[] nums) {
        int index=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                nums[index++]=nums[i];
            }
        }
        for(int i= index;i<nums.length;i++){
            nums[i]=0;
        }
        for (int i: nums){
            System.out.print(i+" ");
        }
    }
}
public class Array_Prob_283_move_zeroes {
    public static void main(String[] args) {
        int []nums= {0,0,2,5,6,3,0,0};
        Solution283 sol= new Solution283();
        sol.moveZeroes(nums);

    }
}


/* Best Solution
*
* class Solution {

    public static void moveZeroes(int[] nums) {
        int b =0;
        for(int i =0;i<nums.length; i++){
            if(nums[i]!=0){
                int temp=nums[i];
                nums[i]=nums[b];
                nums[b]=temp;
                b++;
            }
        }
    }
}*/