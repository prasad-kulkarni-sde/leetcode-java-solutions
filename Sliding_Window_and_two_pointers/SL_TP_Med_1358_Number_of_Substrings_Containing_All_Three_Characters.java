package Sliding_Window_and_two_pointers;

import java.util.HashMap;
import java.util.Map;
/*Given a string s consisting only of characters a, b and c.

Return the number of substrings containing at least one occurrence of all these characters a, b and c.

 */
class Solution1358 {
    public int numberOfSubstrings(String s) {
        int count=0;
        int[] last_seen={-1,-1,-1};
        for (int i = 0; i < s.length(); i++) {
            last_seen[s.charAt(i)-'a']=i;
            count+= 1+ (Math.min(last_seen[2],Math.min(last_seen[0],last_seen[1])));
        }
        return count;
    }
}
public class SL_TP_Med_1358_Number_of_Substrings_Containing_All_Three_Characters {
    public static void main(String[] args) {
        String s = "bbacba";
        System.out.println(new Solution1358().numberOfSubstrings(s));

    }
}

/*on my own -- better approach
*
* class Solution1358 {
    public int numberOfSubstrings(String s) {
        Map<Character,Integer> map= new HashMap<>();
        int count=0,r=0,l=0;
        while(r<s.length()){
            map.put(s.charAt(r),map.getOrDefault(s.charAt(r),0)+1);
            while(map.size()==3){
                count+=s.length()-r;
                map.put(s.charAt(l),map.get(s.charAt(l))-1);
                if(map.get(s.charAt(l))==0){
                    map.remove(s.charAt(l));
                }
                l++;
            }
            r++;
        }
        return count;
    }
}*/