package Sliding_Window_and_two_pointers.Plain_Window;

import java.util.*;

class Solution567 {
    public boolean checkInclusion(String s1, String s2) {
        Map<Character,Integer> map= new HashMap<>();
        for(char ch: s1.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        Map<Character,Integer> set= new HashMap<>();
        int l=0,r=0,required= map.size(),current=0;
        while(r<s2.length()){
            char ch= s2.charAt(r);
            set.put(ch,set.getOrDefault(ch,0)+1);
            if(map.containsKey(ch) && set.get(ch).equals(map.get(ch))) current++;
            while((r-l+1)>s1.length()){
                char ch1= s2.charAt(l);
                if(map.containsKey(ch1)&& set.get(ch1).equals(map.get(ch1))) current--;
                set.put(ch1,set.get(ch1)-1);
                l++;
            }
            if(required==current && (r-l+1)==s1.length()) return true;
            r++;
        }
        return false;
    }
}
public class SL_TP_Med_567_Permutation_in_String {
    public static void main(String[] args) {
       String s1 = "ab", s2 = "eidbaooo";
        System.out.println(new Solution567().checkInclusion(s1,s2));
    }
}
