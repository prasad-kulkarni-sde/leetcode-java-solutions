package Arrays;
class Solution3005 {
    public int maxFrequencyElements(int[] nums) {
        int [] freq=new int[6];
        int sum=0;
        for(int i: nums){
            freq[i]+=1;
        }
        int max= 0;
        for(int i=1;i<nums.length;i++){

            if(freq[nums[i]]>freq[nums[i-1]]){

                max=freq[i];
                sum+=max;
                System.out.println("sum at iterations "+i+" is "+ sum);
            }
            else if(freq[nums[i]]==max){
                sum+=freq[i];
                System.out.println("sum at iterations "+i+" is "+ sum);
            }

        }
        System.out.println("frequency array looks like :");
        for(int i: freq){
            System.out.print(i+" ");
        }
        System.out.println();
        return sum;
    }

}

public class Array_Prob_3005_Count_Elements_With_Maximum_Frequency {
    public static void main(String[] args) {
        int []nums = {1,2,2,3,1,4};
        Solution3005 sol= new Solution3005();

        System.out.println(sol.maxFrequencyElements(nums));

    }
}
