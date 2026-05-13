package Two_Pointers;
// solved using chatGPT

class Solution2486 {
    public int appendCharacters(String s, String t) {
        int i = 0, j = 0;
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                j++;
            }
            i++;
        }
        return t.length() - j;
    }
}

public class TP_Med_2486_Append_Characters_to_String_to_Make_Subsequence {
    public static void main(String[] args) {
        String s = "abz", t = "abc";
        System.out.println(new Solution2486().appendCharacters(s,t));
        System.out.println(s.indexOf("ab"));

    }
}
