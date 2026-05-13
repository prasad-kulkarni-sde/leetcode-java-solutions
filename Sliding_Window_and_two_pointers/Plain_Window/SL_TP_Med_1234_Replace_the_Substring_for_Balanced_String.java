package Sliding_Window_and_two_pointers.Plain_Window;

import java.util.HashMap;
import java.util.Map;

class Solution1234 {
    public int balancedString(String s) {
        int n = s.length();
        Map<Character, Integer> count = new HashMap<>();
        for (char c : s.toCharArray()) {
            count.put(c, count.getOrDefault(c, 0) + 1);
        }

        int k = n / 4;

        if (count.getOrDefault('Q',0) == k &&
                count.getOrDefault('W',0) == k &&
                count.getOrDefault('E',0) == k &&
                count.getOrDefault('R',0) == k) {
            return 0;
        }

        int res = n;
        int l = 0;
        Map<Character, Integer> window = new HashMap<>();

        for (int r = 0; r < n; r++) {
            char c = s.charAt(r);
            window.put(c, window.getOrDefault(c, 0) + 1);

            while (l <= r &&
                    count.getOrDefault('Q',0) - window.getOrDefault('Q',0) <= k &&
                    count.getOrDefault('W',0) - window.getOrDefault('W',0) <= k &&
                    count.getOrDefault('E',0) - window.getOrDefault('E',0) <= k &&
                    count.getOrDefault('R',0) - window.getOrDefault('R',0) <= k) {

                res = Math.min(res, r - l + 1);
                char leftChar = s.charAt(l);
                window.put(leftChar, window.get(leftChar) - 1);
                l++;
            }
        }
        return res;
    }
}

public class SL_TP_Med_1234_Replace_the_Substring_for_Balanced_String {
    public static void main(String[] args) {
        String s= "WQWRQQQW";
        System.out.println(new Solution1234().balancedString(s));
    }
}
