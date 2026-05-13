package Hashmap;

import java.util.HashMap;
import java.util.Map;

class Solution2186 {
    public int minSteps(String s, String t) {
        int[] freq= new int[26];
        for(int i=0;i<s.length();i++){
            char ch= s.charAt(i);
            freq[ch-'a']++;
        }
        for(int i=0;i<t.length();i++){
            char ch= t.charAt(i);
            freq[ch-'a']--;
        }
        int count=0;
        for(int i:freq) {
            if(i!=0)count+=Math.abs(i);
        }
        return count;

    }
}
public class HashMap_Med_2186_Minimum_Number_of_Steps_to_Make_Two_Strings_Anagram_II {
    public static void main(String[] args) {
        String s = "leetcode", t = "coats";
        System.out.println(new Solution2186().minSteps(s,t));

    }
}


/*class Solution2186 {
    public int minSteps(String s, String t) {
        Map<Character,Integer> map= new HashMap<>();
        Map<Character,Integer>set= new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch= s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<t.length();i++){
            char ch= t.charAt(i);
            set.put(ch,set.getOrDefault(ch,0)+1);
        }
        int count=0;
        for(int i=0;i<s.length();i++){
            char ch= s.charAt(i);
            if(!set.containsKey(ch))count++;
            else{
                set.put(ch,set.get(ch)-1);
                if(set.get(ch)==0) set.remove(ch);
            }
        }
        for(int i=0;i<t.length();i++){
            char ch= t.charAt(i);
            if(!map.containsKey(ch))count++;
            else{
                map.put(ch,map.get(ch)-1);
                if(map.get(ch)==0) map.remove(ch);
            }
        }
        return count;

    }
}*/