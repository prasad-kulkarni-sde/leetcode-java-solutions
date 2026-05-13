package Math;
/*You are given a positive integer num consisting only of digits 6 and 9.

Return the maximum number you can get by changing at most one digit (6 becomes 9, and 9 becomes 6).

OMO */
class Solution1323 {
    public int maximum69Number(int num) {
        String x= String.valueOf(num);
        x= x.replaceFirst("6","9");
        return Integer.parseInt(x);
    }
}
public class Math_1323_Maximum_69_Number {
    public static void main(String[] args) {
        int num = 9669;
        Solution1323 sol= new Solution1323();
        System.out.println(sol.maximum69Number(num));
    }
}
