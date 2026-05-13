package Stack;

import java.util.Stack;

class Solution2390 {
    public String removeStars(String s) {

        Stack<Character> stack= new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='*')stack.pop();
            else stack.push(ch);
        }
        System.out.println(stack);
        StringBuilder a= new StringBuilder();
        while (!stack.empty()){
            a.append(stack.peek());
            stack.pop();
        }
        return String.valueOf(a.reverse());

    }
}
public class Stack_Med_2390_Removing_Stars_From_a_String {
    public static void main(String[] args) {
        System.out.println(new Solution2390().removeStars("leet**cod*e"));

    }
}

/**
 * class Solution {
 *     public String removeStars(String s) {
 *         StringBuilder sb = new StringBuilder();
 *         for(char c : s.toCharArray()){
 *             if(c == '*'){
 *                 sb.deleteCharAt(sb.length() - 1);
 *             }else{
 *                 sb.append(c);
 *             }
 *         }
 *         return sb.toString();
 *     }
 * }**/
