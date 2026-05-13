package Bit_Manipulation;

/* Did using striver's latest video */
class Solution191 {
    public int hammingWeight(int n) {
        int count=0;
        while(n>0){
            count+=n&1;
            n>>=1;
        }
        return count;
    }
}
public class Bit_Manip_191_Number_of_1_Bits {
    public static void main(String[] args) {
        int n=128;
        Solution191 sol= new Solution191();
        System.out.println(sol.hammingWeight(n));
    }
}
