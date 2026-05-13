package Arrays;

import java.util.HashMap;
/*
Given two strings s and t, determine if they are isomorphic.

Two strings s and t are isomorphic if the characters in s can be replaced to get t.

All occurrences of a character must be replaced with another character while preserving the order of characters. No two characters may map
to the same character, but a character may map to itself.

Solved using mansi mam lecture
 */
class Solution205 {
    public boolean isIsomorphic(String s, String t) {
        HashMap<Character,Character> mp = new HashMap<>();
        for(int i=0;i<s.length();i++){
            Character s_ch= s.charAt(i);
            Character t_ch= t.charAt(i);

            if (mp.containsKey(s_ch)){
                if (mp.get(s_ch)!= t_ch) return false;
            } else if (mp.containsValue(t_ch)) return false;
            else {
                mp.put(s_ch,t_ch);
            }
        }

        return true;
    }
}

public class Array_Prob_205_Isomorphic_Strings {
    public static void main(String[] args) {
         String s = "egg", t = "add";
         Solution205 sol= new Solution205();
        System.out.println(sol.isIsomorphic(s,t));



    }
}
