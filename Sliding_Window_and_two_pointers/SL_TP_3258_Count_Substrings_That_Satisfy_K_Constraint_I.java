package Sliding_Window_and_two_pointers;
class Solution3258 {
    public int countKConstraintSubstrings(String s, int k) {
        int count=0, l=0,ones=0,zeroes=0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i)=='0') zeroes++;
            else ones++;
            while (ones > k && zeroes > k) {
                if (s.charAt(l) == '0') zeroes--;
                else ones--;
                l++;
            }
            count+=i-l+1;
        }
        return count;

    }
}
public class SL_TP_3258_Count_Substrings_That_Satisfy_K_Constraint_I {
    public static void main(String[] args) {
        String s = "10101";
        int k=1;
        System.out.println(new Solution3258().countKConstraintSubstrings(s,k));

    }
}

/*public int countKConstraintSubstrings(String s, int k) {
        int count=0;
        for(int i=0;i<s.length();i++){
            int ones=0,zeroes=0;
            for(int j=i;j<s.length();j++){
                if(s.charAt(j)=='0')zeroes++;
                else ones++;
                if(ones<=k || zeroes <=k){
                    count++;
                }
            }
        }
        return count;

    }*/