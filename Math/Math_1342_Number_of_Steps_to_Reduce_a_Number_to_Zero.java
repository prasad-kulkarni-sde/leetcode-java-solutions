package Math;

/*
Given an integer num, return the number of steps to reduce it to zero.

In one step, if the current number is even, you have to divide it by 2, otherwise, you have to subtract 1 from it.

 OMO*/
class Solution1342 {
    public int numberOfSteps(int num) {
        int count=0;
        while(num!=0){
            if(num%2==0){
                num/=2;
            }
            else{
                num-=1;
            }
            count++;
        }
        return count;
    }
}
public class Math_1342_Number_of_Steps_to_Reduce_a_Number_to_Zero {
    public static void main(String[] args) {
        int num=14;
        Solution1342 sol= new Solution1342();
        System.out.println(sol.numberOfSteps(num));
    }
}
