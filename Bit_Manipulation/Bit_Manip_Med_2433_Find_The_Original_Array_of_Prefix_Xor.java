package Bit_Manipulation;
// OMO
class Solution2433 {
    public int[] findArray(int[] pref) {
        int[]arr= new int[pref.length];
        int index=1;
        arr[0]=pref[0];
        for(int i=1;i<pref.length;i++){
            arr[i]=   pref[i]^pref[i-1];
        }
        return arr;

    }
}
public class Bit_Manip_Med_2433_Find_The_Original_Array_of_Prefix_Xor {
    public static void main(String[] args) {
        int[]pref = {5,2,0,3,1};
        int[]arr=new Solution2433().findArray(pref);
        for(int i: arr) System.out.print(i+" ");

    }
}
