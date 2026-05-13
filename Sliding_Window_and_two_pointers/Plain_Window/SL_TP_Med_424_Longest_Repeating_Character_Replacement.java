package Sliding_Window_and_two_pointers.Plain_Window;

import java.util.HashMap;
import java.util.Map;

class Solution424 {
    public int characterReplacement(String s, int k) {
        int l = 0, r = 0, max_len = 0;
        Map<Character, Integer> map = new HashMap<>();
        int maxCount = 0;

        while (r < s.length()) {
            map.put(s.charAt(r), map.getOrDefault(s.charAt(r), 0) + 1);
            maxCount = Math.max(maxCount, map.get(s.charAt(r)));

            while ((r - l + 1) - maxCount > k) {
                map.put(s.charAt(l), map.get(s.charAt(l)) - 1);
                if (map.get(s.charAt(l)) == 0) {
                    map.remove(s.charAt(l));
                }
                l++;
            }

            max_len = Math.max(max_len, r - l + 1);
            r++;
        }
        return max_len;
    }
}

public class SL_TP_Med_424_Longest_Repeating_Character_Replacement {
    public static void main(String[] args) {
         String s = "ABAB";
         int k=2;
        System.out.println(new Solution424().characterReplacement(s,k));
    }
}
