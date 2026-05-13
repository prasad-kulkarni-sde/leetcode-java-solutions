package Arrays;

class Solution3289 {
    public int[] getSneakyNumbers(int[] nums) {
        int []freq= new int[101];
        int index=0;
        int [] result= new int[2];
        for(int i=0; i<nums.length;i++){
            freq[nums[i]]+=1;
        }
        for(int i=0; i<nums.length;i++){
            if(freq[nums[i]]>1 && index!=1){
                result[index++]= nums[i];
            }
            else if(freq[nums[i]]>1 && nums[i]!= result[0]){
                result[index++]=nums[i];
            }
            if(index==2){
                return result;
            }
        }
        return result;
    }
}
public class Array_Prob_3289_The_Two_Sneaky_Numbers_of_Digitville {
    public static void main(String[] args) {
      int []nums={1,2,5,6,5,6,3,0};
      Solution3289 sol= new Solution3289();
      int[]result= sol.getSneakyNumbers(nums);
        for(int i: result){
            System.out.print(i+" ");
        }
    }
}
