package Sliding_Window_and_two_pointers;
class Solution1876 {
    public int countGoodSubstrings(String s) {
        int l=0,r=2,count=0;
        while(r<s.length()){
            char ch1= s.charAt(l);
            char ch2= s.charAt(r-1);
            char ch3= s.charAt(r);
            if(ch3!=ch1 && ch3!= ch2 &&  ch1!=ch2){
                count++;
            }
            r++;
            l++;
        }
        return count;
    }
}
public class SL_TP_1876_Substrings_of_Size_Three_with_Distinct_Characters {
    public static void main(String[] args) {
        String s="xyzzaz";
        System.out.println(new Solution1876().countGoodSubstrings(s));
    }
}
