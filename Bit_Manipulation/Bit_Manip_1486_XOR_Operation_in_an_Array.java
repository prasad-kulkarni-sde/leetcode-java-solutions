package Bit_Manipulation;
/*You are given an integer n and an integer start.

Define an array nums where nums[i] = start + 2 * i (0-indexed) and n == nums.length.

Return the bitwise XOR of all elements of nums.

OMO */
class Solution1486 {
    public int xorOperation(int n, int start) {
        int xorr=0;
        for(int i=0;i<n;i++){
            xorr^= start+2*i;
        }
        return xorr;
    }
}
public class Bit_Manip_1486_XOR_Operation_in_an_Array {
    public static void main(String[] args) {
        int n = 5, start = 0;
        Solution1486 sol= new Solution1486();
        System.out.println(sol.xorOperation(n,start));

    }
}
