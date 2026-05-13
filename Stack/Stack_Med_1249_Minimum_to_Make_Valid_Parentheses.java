package Stack;

import java.util.*;

class Solution1249 {
    public String minRemoveToMakeValid(String s) {
        StringBuilder a= new StringBuilder(s);
        Deque<Character> stack= new ArrayDeque<>();
        for(int i=0;i<a.length();i++){
            char ch= a.charAt(i);
            if(ch=='(')stack.push(ch);
            else if(stack.isEmpty() && ch==')'){
                a.deleteCharAt(i);
                i--;
            }
            else if(!stack.isEmpty() && ch==')')stack.pop();
        }

        if (!stack.isEmpty()) {
            List<Integer> list = new ArrayList<>();
            for (int i = 0; i < a.length(); i++) {
                char ch = a.charAt(i);
                if (ch == '(') list.addFirst(i);
                else if (ch == ')') list.removeFirst();
            }
            int count = 0;
            for (int i = list.size()-1; i >= 0; i--) {
                a.deleteCharAt(list.get(i) - count);
                count++;
            }

        }

        return String.valueOf(a);

    }
}
public class Stack_Med_1249_Minimum_to_Make_Valid_Parentheses {
    public static void main(String[] args) {
        System.out.println(new Solution1249().minRemoveToMakeValid("())()((("));

    }
}
