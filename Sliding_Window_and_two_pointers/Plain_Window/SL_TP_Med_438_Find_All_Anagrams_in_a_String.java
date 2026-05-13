package Sliding_Window_and_two_pointers.Plain_Window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution438 {
    public List<Integer> findAnagrams(String s, String p) {
        Map<Character,Integer> map = new HashMap<>();
        for(char ch : p.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int l = 0, r = 0;
        int required = map.size(), current = 0;
        Map<Character,Integer> window = new HashMap<>();
        List<Integer> result = new ArrayList<>();

        while (r < s.length()) {
            char ch = s.charAt(r);
            window.put(ch, window.getOrDefault(ch, 0) + 1);

            if (map.containsKey(ch) && map.get(ch).equals(window.get(ch))) {
                current++;
            }

            // If window size is bigger than p, shrink from left
            while (r - l + 1 > p.length()) {
                char ch1 = s.charAt(l);
                if (map.containsKey(ch1) && map.get(ch1).equals(window.get(ch1))) {
                    current--;
                }
                window.put(ch1, window.get(ch1) - 1);
                l++;
            }

            // If window is valid and same length as p → found an anagram
            if (current == required && (r - l + 1) == p.length()) {
                result.add(l);
            }

            r++;
        }
        return result;
    }
}

public class SL_TP_Med_438_Find_All_Anagrams_in_a_String {
    public static void main(String[] args) {
        String s = "cbaebabacd", p = "abc";
        System.out.println(new Solution438().findAnagrams(s,p));

    }
}
