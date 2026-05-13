package Strings;

/*Balanced strings are those that have an equal quantity of 'L' and 'R' characters.

Given a balanced string s, split it into some number of substrings such that:

Each substring is balanced.
Return the maximum number of balanced strings you can obtain.

Did it using hint */

class Solution1221 {
    public int balancedStringSplit(String s) {
        int count=0;
        int sum=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='L'){
                count++;
            }
            else{count--;}
            if(count==0){
                sum++;
            }

        }
        return sum;
    }
}
public class Strings_1221_Split_a_String_in_Balanced_Strings {
    public static void main(String[] args) {
        String s = "RLRRLLRLRL";
        Solution1221 sol= new Solution1221();
        System.out.println(sol.balancedStringSplit(s));

    }
}
