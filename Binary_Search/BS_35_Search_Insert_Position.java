package Binary_Search;/* So, the question was to return the index where we find "target", if we do not find that, we should return the index where is should've been
*  placed if it was present, though question was to solve with o(log n) complexity, I took o(n) complexity, but it has been accepted either way
*   I did it on my own euuuuuuuuu euuuuuuu */

class Solution35 {
    public int searchInsert(int[] nums, int target) {
        int count=0;
        for(int i=0;i < (nums.length);i++){
            if (nums[i]== target){
                return i;
            }
            if (nums[i]<target){
                count++;
            }
        }

        return count;
    }
}
public class BS_35_Search_Insert_Position {
    public static void main(String[] args) {
        int []nums= {1,3,5,6,7,8,9};
        int target=17;
        Solution35 sol= new Solution35();
        int x =  sol.searchInsert(nums, target);
        System.out.println(x);

    }
}

//Optimal chatGPT solution -

/* public int searchInsert(int[] nums, int target) {
    int left = 0, right = nums.length - 1;

    while (left <= right) {
        int mid = left + (right - left) / 2;

        if (nums[mid] == target) return mid;
        else if (nums[mid] < target) left = mid + 1;
        else right = mid - 1;
    }

    return left;  // this is the correct insert position
}
*/
