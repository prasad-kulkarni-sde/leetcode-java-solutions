package Strings;
/*Given two strings needle and haystack, return the index of the first occurrence of needle in haystack, or -1 if needle is not part of haystack.
*  I did it on my own, though had worst tc*/

class Solution28 {
    public int strStr(String haystack, String needle) {
        for(int i=0; i<haystack.length();i++){
            for(int j=i+1;j<haystack.length()+1;j++){
                if(needle.equals(haystack.substring(i,j))){
                    return i;
                }
            }
        }
        return -1;
    }
}
public class Strings_28_Find_the_Index_of_the_First_Occurrence_in_a_String {
    public static void main(String[] args) {
      String haystack = "sadbutsad", needle = "sad";
      Solution28 sol= new Solution28();
      int result= sol.strStr(haystack,needle);
        System.out.println(result);
    }
}


/* code with best tc
*
* class Solution {
    public int strStr(String haystack, String needle) {
        int m = haystack.length();
        int n = needle.length();

        if (n == 0) return 0; // edge case: empty needle

        for (int i = 0; i <= m - n; i++) {
            int j = 0;
            while (j < n && haystack.charAt(i + j) == needle.charAt(j)) {
                j++;
            }
            if (j == n) {
                return i; // match found
            }
        }

        return -1; // no match found
    }
}*/