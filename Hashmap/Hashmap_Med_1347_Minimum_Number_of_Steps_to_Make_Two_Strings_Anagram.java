package Hashmap;

import java.util.HashMap;
import java.util.Map;

class Solution1347 {
    public int minSteps(String s, String t) {
        Map<Character,Integer> map= new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch= s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int count=0;
        for(int i=0;i<s.length();i++){
            char ch1= t.charAt(i);
            if(!map.containsKey(ch1)) count++;
            else{
                map.put(ch1,map.get(ch1)-1);
                if(map.get(ch1)==0) map.remove(ch1);
            }
        }
        return count;

    }
}
public class Hashmap_Med_1347_Minimum_Number_of_Steps_to_Make_Two_Strings_Anagram {
    public static void main(String[] args) {
        String s= "leetcode", t = "practice";
        System.out.println(new Solution1347().minSteps(s,t));

    }
}

/** Optimal Solution

 class Solution {
 public int minSteps(String s, String t) {

 int[] f1 = new int[26];
 int[] f2 = new int[26];

 for(char c : s.toCharArray())
 f1[c - 'a']++;

 for(char c : t.toCharArray())
 f2[c-'a']++;

 int ans = 0;

 for(int i=0; i<26; i++) {
 if(f2[i] > f1[i])
 ans += f2[i] - f1[i];
 }

 return ans;
 }
 }*/