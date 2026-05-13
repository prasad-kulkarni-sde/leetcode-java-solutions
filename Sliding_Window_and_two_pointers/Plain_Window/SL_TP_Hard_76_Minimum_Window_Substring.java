package Sliding_Window_and_two_pointers.Plain_Window;

import java.util.HashMap;
import java.util.Map;
// OMO
class Solution76 {
    public String minWindow(String s, String t) {
        Map<Character,Integer> map= new HashMap<>();
        for(char ch :t.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int l=0,r=0,min_len=Integer.MAX_VALUE, required=0,current=map.size();
        String a="";
        Map<Character,Integer> map1= new HashMap<>();
        while(r<s.length()){
            char ch= s.charAt(r);
            map1.put(ch,map1.getOrDefault(ch,0)+1);
            if(map.containsKey(ch) && map.get(ch).equals(map1.get(ch))) required++;
            while(required==current){
                char ch1= s.charAt(l);
                if(min_len>(r-l+1)){
                    min_len= (r-l+1);
                    a= s.substring(l,r+1);
                }
                map1.put(ch1,map1.get(ch1)-1);
                if(map.containsKey(ch1)&&(map.get(ch1)>map1.get(ch1))) required--;
                l++;
            }
            r++;

        }
        return a;
    }
}
public class SL_TP_Hard_76_Minimum_Window_Substring {
    public static void main(String[] args) {
        String s = "ADOBECODEBANC", t = "ABC";
        System.out.println(new Solution76().minWindow(s,t));

    }
}
