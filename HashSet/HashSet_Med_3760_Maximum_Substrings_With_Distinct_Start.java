package HashSet;

import java.util.HashSet;
import java.util.Set;

class Solution3760 {
    public int maxDistinct(String s) {
        Set<Character> set= new HashSet<>();
        for(int i=0;i<s.length();i++){
            set.add(s.charAt(i));
        }
        return set.size();

    }
}
public class HashSet_Med_3760_Maximum_Substrings_With_Distinct_Start {
    public static void main(String[] args) {
        String s=  "abab";
        System.out.println(new Solution3760().maxDistinct(s));

    }
}
