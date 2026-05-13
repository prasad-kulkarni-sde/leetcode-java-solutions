package Strings;
/*You are given a string s. The score of a string is defined as the sum of the absolute difference between the ASCII values of adjacent characters.

Return the score of s. I did it on my own*/
class Solution3110 {
    public int scoreOfString(String s) {
        int sum=0;
        for(int i=1; i<s.length();i++){
            sum+= Math.abs(s.charAt(i) - s.charAt(i-1));
        }
        return sum;
    }
}
public class Strings_3110_Score_of_a_String {
    public static void main(String[] args) {
        String s = "hello";
        Solution3110 sol= new Solution3110();
        int sum= sol.scoreOfString(s);
        System.out.println(sum);
    }
}
