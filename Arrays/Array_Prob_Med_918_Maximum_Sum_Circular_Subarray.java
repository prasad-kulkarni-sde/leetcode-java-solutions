package Arrays;
/*Given a circular integer array nums of length n, return the maximum possible sum of a non-empty subarray of nums.

A circular array means the end of the array connects to the beginning of the array. Formally, the next element of nums[i] is nums[(i + 1) % n]
 and the previous element of nums[i] is nums[(i - 1 + n) % n].

A subarray may only include each element of the fixed buffer nums at most once. Formally, for a subarray nums[i], nums[i + 1], ..., nums[j],
 there does not exist i <= k1, k2 <= j with k1 % n == k2 % n.

 Solved using Striver and ChatGpt
 */
class Solution918 {
    public int maxSubarraySumCircular(int[] nums) {
        int total=0;
        int maxSum = nums[0], curMax = 0;
        int minSum = nums[0], curMin = 0;

        for(int num :nums){
            curMax= Math.max(curMax+num,num);
            maxSum= Math.max(maxSum,curMax);

            curMin= Math.min(curMin+num,num);
            minSum= Math.min(minSum,curMin);

            total+=num;
        }
        if(maxSum<0){
            return maxSum;
        }
        return Math.max(maxSum,total-minSum);

    }
}

public class Array_Prob_Med_918_Maximum_Sum_Circular_Subarray {
    public static void main(String[] args) {
         int[]nums = {5,-3,5};
         Solution918 sol = new Solution918();
        System.out.println(sol.maxSubarraySumCircular(nums));
    }
}

/*How the method works (quick recap)

Track max subarray sum (normal Kadane): curMax, maxSum

Track min subarray sum (Kadane on the negative side): curMin, minSum

Track total sum of the array: total

Answer =

If all numbers are negative → return maxSum

Else → max(maxSum, total - minSum)

total - minSum is the best circular sum (wrap-around), i.e., “take everything except the worst middle chunk”.

Example 1: nums = [5, -3, 5] (circular wins)

Initialize: total=0, curMax=0, maxSum=5, curMin=0, minSum=5

i	num	curMax = max(curMax+num, num)	maxSum	curMin = min(curMin+num, num)	minSum	total
0	5	max(0+5, 5) = 5	5	min(0+5, 5) = 5	5	5
1	-3	max(5-3, -3) = 2	5	min(5-3, -3) = -3	-3	2
2	5	max(2+5, 5) = 7	7	min(-3+5, 5) = 2	-3	7

End: maxSum = 7, minSum = -3, total = 7

Circular candidate = total - minSum = 7 - (-3) = 10

Final answer = max(7, 10) = 10 → take [5] + [5] by wrapping around ✅

Example 2: nums = [1, -2, 3, -2] (non-circular wins)

Initialize: total=0, curMax=0, maxSum=1, curMin=0, minSum=1

Step summary (values after each element):

num=1 → curMax=1, maxSum=1; curMin=1, minSum=1; total=1

num=-2 → curMax=-1, maxSum=1; curMin=-2, minSum=-2; total=-1

num=3 → curMax=3, maxSum=3; curMin=1, minSum=-2; total=2

num=-2 → curMax=1, maxSum=3; curMin=-2, minSum=-2; total=0

Circular candidate = total - minSum = 0 - (-2) = 2

Final answer = max(3, 2) = 3 → best is the normal subarray [3] ✅

Example 3: nums = [-3, -2, -3] (all negative → special case)

After the pass you’ll get maxSum = -2, minSum = -8, total = -8

Since maxSum < 0, return maxSum directly = -2
(Because total - minSum = 0 would mean taking an empty subarray, which is invalid.)

Why this works

Non-circular best: standard Kadane (maxSum)

Circular best: wrapping means we keep the ends and exclude a middle block; the best block to exclude is the minimum subarray → total - minSum.


-----------could you explain logic behind "total - minSum is the best circular sum (wrap-around), i.e., “take everything except the worst
           middle chunk” and why because of this subarrays behaviour becomes circular


Great follow-up 👌 — this is the heart of why the “total − minSum” trick works for circular subarrays. Let’s carefully build the intuition.

1. Normal (non-circular) Kadane

Kadane just finds the maximum contiguous block inside the array.
Example:
[1, -2, 3, -2] → max = [3]

But when the array is circular, a valid subarray can “wrap around” from the end back to the start.

2. How wrapping actually works

Imagine the array is connected end-to-end like a circle:

[5, -3, 5]
 ^       ^
 |       |
 end --> start (circle)


In a wrapped subarray, you’re essentially taking two parts:

A prefix (from the beginning)

A suffix (from the end)
Together, they form one contiguous subarray if you think of the array as circular.

Example:

Take suffix [5] (last element)

Take prefix [5] (first element)

Together, they form [5, 5] in the circle.

3. Key Insight: Wrapping = Excluding a Middle Block

Instead of directly thinking about “joining ends,” notice this:

If you take everything in the array, you cover the full circle.

If you remove one contiguous block in the middle, what remains is exactly a wrapped subarray.

So:

Circular subarray = Total array − Some middle chunk

4. Which middle chunk to remove?

We want to maximize the sum.

“Total array” has sum = total

Removing a middle chunk subtracts its sum from total

So we should remove the minimum subarray (the “worst” chunk).

That’s why:

maxCircular = total − minSum

5. Why it works

Let’s check with [5, -3, 5]:

total = 7

minSum = -3 (the “bad” middle block [−3])

total − minSum = 10 → corresponds to taking [5] + [5]

Visually:

Original: [5, -3, 5]
Remove minSubarray [-3]
Remaining: [5] + [5] = circular subarray

6. Edge case: all negatives

If every element is negative:

minSum = total (because the whole array is the “minimum block”)

Then total − minSum = 0 → which is invalid (empty subarray).

So in this case, we fallback to normal Kadane’s result (maxSum), which correctly gives the least negative element.

✅ So the whole idea is:

Wrapping = keep prefix + suffix

Equivalent to: take total sum − the contiguous block you don’t want

To maximize, exclude the minimum subarray.*/ // Explination