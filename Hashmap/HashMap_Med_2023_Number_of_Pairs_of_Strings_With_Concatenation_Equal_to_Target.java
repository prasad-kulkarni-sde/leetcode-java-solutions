package Hashmap;
class Solution2023 {
    public int numOfPairs(String[] nums, String target) {
        int count=0;
        for(int i=0;i<nums.length;i++){
            for(int j=0;j<nums.length;j++){
                if(i!=j && ((nums[i]+nums[j]).equals(target))) count++;
            }
        }
        return count;

    }
}
public class HashMap_Med_2023_Number_of_Pairs_of_Strings_With_Concatenation_Equal_to_Target {
    public static void main(String[] args) {
        String []nums = {"777","7","77","77"};
        String target = "7777";
        System.out.println(new Solution2023().numOfPairs(nums,target));

    }
}
