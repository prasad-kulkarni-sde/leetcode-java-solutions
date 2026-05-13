package Strings;
/*You are given a 0-indexed array of string words and two integers left and right.

A string is called a vowel string if it starts with a vowel character and ends with a vowel character where vowel characters are 'a', 'e', 'i', 'o', and 'u'.

Return the number of vowel strings words[i] where i belongs to the inclusive range [left, right].

 OMO*/
class Solution2586 {
    public boolean is_vowel(char a){
        if(a=='a'||a=='e'||a=='i'||a=='o'||a=='u') return true;
        return false;
    }
    int count=0;
    public int vowelStrings(String[] words, int left, int right) {
        for(int i=left;i<=right;i++){
            if(is_vowel(words[i].charAt(0))&& is_vowel(words[i].charAt(words[i].length()-1)))               count++;
        }

        return count;

    }
}
public class String_2586_Count_the_Number_of_Vowel_Strings_in_Range {
    public static void main(String[] args) {
       String[]words = {"are","amy","u"};
       int left = 0, right = 2;
        System.out.println(new Solution2586().vowelStrings(words,left,right));
    }
}
