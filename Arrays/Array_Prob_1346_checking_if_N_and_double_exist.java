package Arrays;/* Here, I needed to make sure I'm returning true or false based on whether i and j (i/2) exist in same array
* I did it on my own :)*/

class Solution1346 {
    public boolean checkIfExist(int[] arr) {
        for(int i=0;i<arr.length;i++){
            for(int j=arr.length-1; j>=0 ;j--){
                if(j==i){
                    continue;
                }
                if (arr[i]==arr[j]*2){
                    return true;
                }
            }
        }
        return false;
    }
}
public class Array_Prob_1346_checking_if_N_and_double_exist {
    public static void main(String[] args) {
        int [] nums= {1,4,9,33,55,99,666};
        Solution1346 sol= new Solution1346();
        boolean is_that_so= sol.checkIfExist(nums);
        System.out.println(is_that_so);

    }
}
