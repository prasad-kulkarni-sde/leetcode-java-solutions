package Stack;

import java.util.Stack;

class Solution1190 {
    public String reverseParentheses(String s) {
        StringBuilder a= new StringBuilder(s);
        Stack<Integer> stack= new Stack<>();
        int i=0;
        while(true){
            char ch=a.charAt(i);
            if(ch=='(')stack.push(i);
            else if(ch==')'){
                StringBuilder b= new StringBuilder(a.substring(stack.peek(),i+1));
                a.replace(stack.peek(),i+1,String.valueOf(b.reverse()));
                a.deleteCharAt(stack.pop());
                a.deleteCharAt(i-1);
                i=-1;
                stack.empty();
            }

            i++;
            if(i>=a.length())break;
        }
        return String.valueOf(a);


    }
}
public class Stack_Med_1190_Reverse_Substrings_Between_Each_Pair_of_Parentheses {
    public static void main(String[] args) {
        System.out.println(new Solution1190().reverseParentheses("((eqk((h))))"));

    }
}
