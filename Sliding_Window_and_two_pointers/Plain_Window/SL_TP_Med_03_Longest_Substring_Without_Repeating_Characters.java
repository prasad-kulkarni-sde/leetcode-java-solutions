package Sliding_Window_and_two_pointers.Plain_Window;

//Given a string s, find the length of the longest substring without duplicate characters.

import java.util.HashMap;
import java.util.Map;

class Solution {
    public int lengthOfLongestSubstring(String s) {
        int len = 0, max = 0,l=0,r=0;
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            if (map.containsKey(s.charAt(i)) && map.get(s.charAt(i)) >= l && map.get(s.charAt(i)) <= r) {
                l= map.get(s.charAt(i))+1;
                max= Math.max(max, r-l+1);
                map.put(s.charAt(i), i);
            }
            else {
                map.put(s.charAt(i), i);
                max= Math.max(max, r-l+1);
            }
            r++;
        }
        return max;
    }

}

public class SL_TP_Med_03_Longest_Substring_Without_Repeating_Characters {
    public static void main(String[] args) {
        String s="abcabcbb";
        System.out.println(new Solution().lengthOfLongestSubstring(s));
    }
}

/* Below is the brute force approach
*
* class Solution {
    public int lengthOfLongestSubstring(String s) {
        int len = 0, max = 0;
        for (int i = 0; i < s.length(); i++) {
            int[] hash = new int[256];
            for (int j = i; j < s.length(); j++) {
                if (hash[s.charAt(j)] == 1) {
                    break;
                }
                len = j - i + 1;
                max = Math.max(max, len);
                hash[s.charAt(j)] = 1;
            }
        }
        return max;
    }

}*/

/*Alternate good code -
*
* class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 0,l=0,r=0;
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            if (map.containsKey(s.charAt(i))) {
                l= Math.max(l,map.get(s.charAt(i))+1);
                max= Math.max(max, r-l+1);
                map.put(s.charAt(i), i);
            }
            else {
                map.put(s.charAt(i), i);
                max= Math.max(max, r-l+1);
            }
            r++;
        }
        return max;
    }

}*/