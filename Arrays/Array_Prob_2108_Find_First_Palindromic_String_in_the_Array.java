package Arrays;
/*Given an array of strings words, return the first palindromic string in the array. If there is no such string, return an empty string "".

A string is palindromic if it reads the same forward and backward.

Worst tc ever..................................................................................
*/
class Solution2108 {
    public String firstPalindrome(String[] words) {

        for (String word : words) {
           String a = "";
            for (int j = word.length()-1; j >=0 ; j--) {
                if ((word.length() % 2) != 0) {
                    a+=(word.charAt(j));
                }
            }
            if (a.equals(word)) {
                return word;
            }
        }
        return "";
    }
}
public class Array_Prob_2108_Find_First_Palindromic_String_in_the_Array {
    public static void main(String[] args) {
        String[]words = {"abc","car","ada","racecar","cool"};
        Solution2108 sol= new Solution2108();

    }
}

/* Better solution
*
* class Solution {
    boolean isPallindrome(String word) {
        int n = word.length();
        for (int i = 0; i < n/2; i++) {
            if (word.charAt(i) != word.charAt(n-i-1)) {
                return false;
            }
        }
        return true;
    }
    public String firstPalindrome(String[] words) {
        for (String word : words) {
            if (isPallindrome(word)) {
                return word;
            }
        }
        return "";
    }
}*/