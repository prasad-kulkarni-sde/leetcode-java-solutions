package Stack;
class Solution1526 {
    public int minNumberOperations(int[] target) {
        int ans=target[0];
        for(int i=1;i<target.length;i++){
            if(target[i]>target[i-1])ans+= target[i]-target[i-1];
        }
        return ans;

    }
}
public class Stack_Hard_1526_Minimum_Number_of_Increments_on_Subarrays_to_Form_a_Target_Array {
    public static void main(String[] args) {
        System.out.println(new Solution1526().minNumberOperations(new int[]{1,2,3,4,5,2,3}));

    }
}
