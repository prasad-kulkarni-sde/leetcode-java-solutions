package Arrays;/*Here, I simply had to remove val element from an array, though it was easy problem, took me 30+ minutes, tin this, just replacement
  of other element in place of val element was expected as arrays doesn't allow removing element
   It is also an ChatGPT solution */

class Solution {
    public int removeElement(int[] nums, int val) {
        int j=0;
        for(int i=0;i<nums.length;i++){

            if(nums[i]!=val){
                nums[j]=nums[i];
                j++;
            }
        }
        return j;
    }
}
public class Array_Prob_27 {
    public static void main(String[] args) {
        int [] arr= new int[]{1,2,1,5,6};
        int val= 1;
        Solution sol= new Solution();
        int k= sol.removeElement(arr,val);
        System.out.println(k);
    }
}

