package Two_Pointers;
// Editorial : (
class Solution1963 {
    public int minSwaps(String s) {
        int swap=0;
        for(int i=0;i<s.length();i++){
            char ch= s.charAt(i);
            if(ch=='[') swap++;
            else{
                if(swap>0)swap--;
            }
        }
        return (swap+1)/2;
    }
}
public class TP_Med_1963_Minimum_Number_of_Swaps_to_Make_the_String_Balanced {
    public static void main(String[] args) {
        String s = "]]][[[";
        System.out.println(new Solution1963().minSwaps(s));

    }
}
