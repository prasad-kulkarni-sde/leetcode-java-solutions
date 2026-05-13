package Math;
class Solution1390 {
    public int sumFourDivisors(int[] nums) {
        int answer=0;
        for(int i:nums){
            int sum=0,count=0;
            for(int j=1;j<=Math.sqrt(i);j++){
                if(i%j==0){
                    count++;
                    sum+=j;
                    if(j!=i/j){
                        sum+=i/j;
                        count++;
                    }
                }
            }
            if(count==4)answer+= sum;
        }
        return answer;

    }
}
public class Math_med_1390_Four_Divisors {
    public static void main(String[] args) {
        int[]nums = {21,4,7};
        System.out.println(new Solution1390().sumFourDivisors(nums));

    }
}
