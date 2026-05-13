package Greedy_Algorithm;
class Solution678 {
    public boolean checkValidString(String s) {
        int min=0,max=0;
        char[]ch= s.toCharArray();
        for (char c : ch) {
            if (c == '(') {
                min++;
                max++;
            } else if (c == ')') {
                min--;
                max--;
            } else {
                min--;
                max++;
            }
            if (min < 0) min = 0;
            if (max < 0) return false;
        }
        return min==0;


    }
}

public class Greedy_Med_678_Valid_Parenthesis_String {
    public static void main(String[] args) {
         String s =  "(((((*(()((((*((**(((()()*)()()()*((((**)())*)*)))))))(())(()))())((*()()(((()((()*(())*(()**)()(())";
        System.out.println(new Solution678().checkValidString(s));
    }
}
