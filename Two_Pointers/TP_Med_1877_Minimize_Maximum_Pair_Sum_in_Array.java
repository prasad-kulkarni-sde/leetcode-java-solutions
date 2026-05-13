package Two_Pointers;
import java.util.Arrays;
// OMO

class Solution1877 {
    public int minPairSum(int[] nums) {
        Arrays.sort(nums);
        int l=0,r=nums.length-1,max=0;
        while(l<r){
            max= Math.max(max,nums[l]+nums[r]);
            l++;
            r--;
        }
        return max;

    }
}
public class TP_Med_1877_Minimize_Maximum_Pair_Sum_in_Array {
    public static void main(String[] args) {
        int[]nums = {3,5,4,2,4,6};
        System.out.println(new Solution1877().minPairSum(nums));

    }
}

/*This follows the Greedy Two-Pointer Pattern.

If you think about it:

The largest number must be paired with something.

If you don’t pair it with the smallest number, then the sum will be even larger.

So the optimal strategy is always pair extremes.

That’s why you don’t need to try all possible pairings (which would be factorial in complexity).

🔹 Complexity

Sorting: O (n log n)
Two pointers scan: O(n)
Total: O(n log n)

This is optimal because sorting is necessary (we need order).

So yes — your solution is optimal and clean.

🔑 Patterns Learned

Greedy pairing → pair smallest with largest to balance sums.

Two-pointer after sorting → a recurring trick in array problems.*/