package Strings;

import java.util.HashMap;
import java.util.Map;
/*You are given a string s consisting of lowercase English letters ('a' to 'z').

Your task is to:

Find the vowel (one of 'a', 'e', 'i', 'o', or 'u') with the maximum frequency.
Find the consonant (all other letters excluding vowels) with the maximum frequency.
Return the sum of the two frequencies.

Note: If multiple vowels or consonants have the same maximum frequency, you may choose any one of them. If there are no vowels or no consonants in the string, consider their frequency as 0.

The frequency of a letter x is the number of times it occurs in the string.

Successfully solved on my own*/

class Solution3541 {
    public int maxFreqSum(String s) {
        int vow_freq= 0;
        int conso=0;
        Map<Character,Integer> vow=new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char c= s.charAt(i);
            if (vow.containsKey(c)){
                vow.put(c,vow.get(c)+1);
            }
            else {
                vow.put(c, 1);
            }
        }
        for (var i: vow.entrySet()){
            if (i.getKey()=='a'||i.getKey()=='e'||i.getKey()=='i'||i.getKey()=='o'||i.getKey()=='u'){
                vow_freq= Math.max(vow_freq,i.getValue());
            }
            else{
                conso= Math.max(conso,i.getValue());
            }
        }
        return vow_freq+conso;
    }
}
public class Strings_3541_Find_Most_Frequent_Vowel_and_Consonant {
    public static void main(String[] args) {
        String s =  "successes";
        Solution3541 sol= new Solution3541();
        System.out.println(sol.maxFreqSum(s));
    }

}
/*Though best solution is by using char array
*
* class Solution {
    public int maxFreqSum(String s) {
        int[] frq=new int[26];
        // for(char c:s.toCharArray()){
        //     frq[c-'a']++;
        // }
        int  vowfr=0;
        int confr=0;
        for(char c:s.toCharArray()){
            int i=c-'a';
            frq[i]++;
             if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u'){
                vowfr=Math.max(vowfr,frq[i]);
             }
             else{
                confr=Math.max(confr,frq[i]);
             }
        }
        //     int curVow=0;
        //     int curCon=0;
        //     for(char ch:s.toCharArray()){
        //         if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u'){
        //             if(c==ch){
        //                 curVow+=1;
        //                 vowfr=Math.max(curVow,vowfr);

        //             }
        //         }
        //         else{
        //             if(c==ch){
        //                 curCon+=1;
        //                 confr=Math.max(curCon,confr);

        //             }
        //         }

        //     }
        // }


        return vowfr+confr;
    }
}*/