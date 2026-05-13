package Arrays;

// I needed to remove duplicates in place and make sure that only one instance of duplicated elements appears in array, after that I needed
//   to return the length of newly formed array
// It is chatGpt solution as I was not able to solve it even after spending 45 minutes
class Solution26{
    public int removeDuplicates(int[]nums){
        if (nums.length==0){
            return 0;
        }
        int index=1;
        for (int i = 1; i < nums.length ; i++) {
            if (nums[i]!=nums[i-1]){
                nums[index]= nums[i];
                index++;
            }
        }
        return index;
    }
}

public class Array_Prob_26 {
    public static void main(String[] args) {
        int [] arr= new int[]{1,1,2};
        Solution26 sol= new Solution26();
        int k= sol.removeDuplicates(arr);
        System.out.println(k);
        for(int ar:arr){
            System.out.print(ar+" ");
        }
    }
}

/* Clear your mind and read properly, here, what we did is just replace unique element with duplicate element

 1. We started with index 1 because element at index 0 is unique already so it will be already included in nums array, and
    we're not changing it.
2. We're comparing i with i-1, if it is similar, we move on and do not increment index variable
3. If i and i-1 are different, we add i to nums[index] and increment index variable
*/