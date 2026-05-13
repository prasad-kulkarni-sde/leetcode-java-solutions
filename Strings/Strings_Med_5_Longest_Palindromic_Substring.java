package Strings;

import java.util.HashMap;
import java.util.Map;

class Solution {
    public String longestPalindrome(String s) {
        String longest_palindorme="";
        Map<Character,Integer> map= new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch= s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int l=0,r=0,max=0;
        StringBuilder a= new StringBuilder();
        while(r<s.length() && l<s.length()-1){
            while(map.get(s.charAt(l))==1 && l<s.length()-1){
                if(l==r)r++;
                l++;
            }
            a.append(s.charAt(r));
            map.put(s.charAt(r),map.get(s.charAt(r))-1);
            if(String.valueOf(a).equals(String.valueOf(a.reverse())) && a.length()>max){
                max=a.length();
                longest_palindorme= String.valueOf(a);
            }

            r++;
        }
        return longest_palindorme;

    }
}
public class Strings_Med_5_Longest_Palindromic_Substring {
    public static void main(String[] args) {


    }
}
