package Strings;
/*You are given two strings word1 and word2. Merge the strings by adding letters in alternating order, starting with word1. If a string is longer than the other, append the additional letters onto the end of the merged string.

Return the merged string.

 OMO */
class Solution1768 {

    public String mergeAlternately(String word1, String word2) {
        int index1=0,index2=0;
        int max=Math.max(word1.length(),word2.length());
        String a="";
        for(int i=0;i<max;i++){
            if(index1<word1.length()) a+=word1.charAt(index1++);
            if(index2<word2.length()) a+=word2.charAt(index2++);
        }
        return a;
    }
}
public class Strings_1768_Merge_Strings_Alternately {
    public static void main(String[] args) {
        String word1 = "abc", word2 = "pqr";
        System.out.println(new Solution1768().mergeAlternately(word1,word2));

    }
}
