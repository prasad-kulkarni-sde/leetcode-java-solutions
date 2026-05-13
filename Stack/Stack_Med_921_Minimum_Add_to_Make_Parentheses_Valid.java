package Stack;

import java.util.Stack;

class Solution921 {
    public int minAddToMakeValid(String s) {
        Stack<Character>stack= new Stack<>();
        stack.push(s.charAt(0));
        for(int i=1;i<s.length();i++){
            char ch =s.charAt(i);
            if(!stack.isEmpty()&&stack.peek()=='(' && ch==')')stack.pop();
            else stack.add(ch);
        }
        return stack.size();

    }
}
public class Stack_Med_921_Minimum_Add_to_Make_Parentheses_Valid {
    public static void main(String[] args) {
        System.out.println(new Solution921().minAddToMakeValid("(()"));

    }
}
