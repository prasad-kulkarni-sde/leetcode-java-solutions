package Strings;

import java.util.HashMap;
import java.util.Map;

class Solution392 {
    public boolean isSubsequence(String s, String t) {
        int[]ch= new int[26];
        for(int i=0;i<s.length();i++){
            ch[s.charAt(i)-'a']++;
        }
        int r=0,l=0;
        while(r<t.length() && l<s.length()){
            if(t.charAt(r)==s.charAt(l)){
                ch[s.charAt(l)-'a']--;
                l++;
            }
            r++;
        }
        for(int i:ch) if(i>0) return false;
        return true;
    }
}
public class Strings_392_Is_Subsequence {
    public static void main(String[] args) {
        String s = "abc", t = "ahbgdc";
        System.out.println(new Solution392().isSubsequence(s,t));

    }
}

/*another approach
*
* class Solution {
    public boolean isSubsequence(String s, String t) {
       int r=0,l=0;
       while(r<t.length() && l<s.length()){
           if(t.charAt(r)==s.charAt(l)){
              l++;
           }
           r++;
       }
        return l== s.length();
    }
}*/