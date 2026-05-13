package Two_Pointers;
// OMO
class Solution2460 {
    public int[] applyOperations(int[] nums) {
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]==nums[i+1]) {
                nums[i]*=2;
                nums[i+1]=0;
            }
        }
        int[]arr2= new int[nums.length];
        int index=0;
        for(int i:nums){
            if(i!=0) arr2[index++]=i;
        }
        return arr2;

    }
}
public class TP_2460_Apply_Operations_to_an_Array {
    public static void main(String[] args) {
        int []nums = {1,2,2,1,1,0};
        int[]arr= new Solution2460().applyOperations(nums);
        for(int i:arr) System.out.print(i+" ");
        StringBuilder a= new StringBuilder("fdfsgsrhs");
        a.deleteCharAt(0);
        System.out.println(a);
        String c= "dsbfjbjgvv";
        String b= c.substring(0,7);
        System.out.println(b);


    }
}
