package Math;

/*Given two integers, num and t. A number x is achievable if it can become equal to num after applying the following operation at most t times:

Increase or decrease x by 1, and simultaneously increase or decrease num by 1.
Return the maximum possible value of x.

I did it on my own*/


class Solution2769 {
    public int theMaximumAchievableX(int num, int t) {
        return num+t*2;
    }
}
public class Math_2769_Find_the_Maximum_Achievable_Number {
    public static void main(String[] args) {
        int num=4,t=1;
        Solution2769 sol= new Solution2769();
        System.out.println(sol.theMaximumAchievableX(num,t));

    }
}
