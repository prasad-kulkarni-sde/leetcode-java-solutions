package Two_D_Arrays;
class Solution961 {
    public int repeatedNTimes(int[] nums) {
        int[]freq= new int[100000];
        for(int i:nums)freq[i]++;
        int n= nums.length/2;
        for(int i:nums) if(freq[i]==n) return i;
        return 0;

    }
}
public class Two_D_961_N_Repeated_Element_in_Size_2N_Array {
    public static void main(String[] args) {
        int[]nums = {1,2,3,3};
        System.out.println(new Solution961().repeatedNTimes(nums));

    }
}
