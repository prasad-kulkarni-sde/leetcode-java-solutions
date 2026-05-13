package Sliding_Window_and_two_pointers;

import java.util.HashMap;
import java.util.Map;

class Solution340{
    public int longest_substring_with_k_char(String s,int k){
        int max_len=0,l=0,r=0;
        Map<Character,Integer> map= new HashMap<>();
        while(r<s.length()) {
            map.put(s.charAt(r),map.getOrDefault(s.charAt(r),0)+1);
            while(map.size()>k){
                map.put(s.charAt(l),map.get(s.charAt(l))-1);
                if (map.get(s.charAt(l))==0){
                    map.remove(s.charAt(l));
                }
                l++;
            }
            max_len= Math.max(max_len,r-l+1);
            r++;
        }


        return max_len;
    }
}
public class SL_TP_Med_340_Longest_Substring_with_atmost_k_distinct_characters {
    public static void main(String[] args) {
        String s= "aaabbccd";
        System.out.println(new Solution340().longest_substring_with_k_char(s,2));

    }
}

/* brute force

for (int i = 0; i < s.length(); i++) {
            map.clear();
            for (int j = i; j < s.length(); j++) {
                if (map.containsKey(s.charAt(j))) map.put(s.charAt(j),map.get(s.charAt(j))+1);
                else map.put(s.charAt(j),1);
                if (map.size()>k) break;
                else  max_len= Math.max(j-i+1,max_len);
            }*/

/*optimized further
*
*     public int longest_substring_with_k_char(String s,int k){
        int max_len=0,l=0,r=0;
        Map<Character,Integer> map= new HashMap<>();
        while(r<s.length()) {
            map.put(s.charAt(r),map.getOrDefault(s.charAt(r),0)+1);
            if(map.size()>k){
                map.put(s.charAt(l),map.get(s.charAt(l))-1);
                if (map.get(s.charAt(l))==0){
                    map.remove(s.charAt(l));
                }
                l++;
            }
            if (map.size()<=k) {
                max_len = Math.max(max_len, r - l + 1);
                r++;
            }
        }

        return max_len;
    }
}*/