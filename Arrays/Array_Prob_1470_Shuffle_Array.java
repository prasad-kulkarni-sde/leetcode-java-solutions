package Arrays;/* Here, I needed to shuffle the array 1,2,3,4,5,6 so that it will become 1,4,2,5,3,6
* I did it on my own*/

class Solution1470 {
    public int[] shuffle(int[] nums, int n) {
        int [] result= new int[nums.length];
        int index=0;
        for(int i=0;i<n;i++){
            result[index]=nums[i];
            index+=2;
        }
        index=1;
        for(int i=n;i<nums.length;i++){
            result[index]=nums[i];
            index+=2;
        }
        return result;

    }
}

public class Array_Prob_1470_Shuffle_Array {
    public static void main(String[] args) {
       int[]arr= {1,2,3,4,5,6};
       Solution1470 sol= new Solution1470();
       int arr2[]= sol.shuffle(arr, arr.length/2);
       for(int i: arr2){
           System.out.print(i+" ");
       }
    }

}
