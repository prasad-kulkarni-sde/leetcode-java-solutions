package Arrays;

/* Easy problem, solved on my own, needed to duplicate elements of an  array twice and return new array*/
class Solution1929 {
    public int[] getConcatenation(int[] nums) {
        int index=0;
        int []arr= new int[(nums.length*2)];
        for(int i=0;i<arr.length;i++){
            if(i<nums.length){
                arr[i]=nums[i];
            }
            else{
                arr[i]=nums[index];
                index++;
            }
        }
        return arr;
    }
}
public class Array_Prob_1929_concating_arrays {
    public static void main(String[] args) {
       int [] arr= new int[]{2,6,4};
       Solution1929 sol= new Solution1929();
       int [] arr2= sol.getConcatenation(arr);
       for (int i : arr2){
           System.out.print(i+" ");
       }
    }
}
