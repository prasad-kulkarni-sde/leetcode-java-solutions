package Strings;


import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

class Solution2744 {
    public int maximumNumberOfStringPairs(String[] words) {
        int count=0;
        Set<String> map = new HashSet<>(Arrays.asList(words));
        for (String i: words) {
            StringBuilder a= new StringBuilder(i);
            map.remove(i);
            if (map.contains(String.valueOf(a.reverse()))) count++;
        }
        return count;
    }
}
public class Strings_2744_Find_Maximum_Number_of_String_Pairs {
    public static void main(String[] args) {
        String[]words = {"cd","ac","dc","ca","zz"};
        System.out.println(new Solution2744().maximumNumberOfStringPairs(words));

    }
}
