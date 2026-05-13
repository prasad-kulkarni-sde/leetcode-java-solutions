package Stack;

import java.util.HashSet;
import java.util.Set;
import java.util.Stack;

class Solution1106 {
    public boolean parseBoolExpr(String s) {
        Stack<Character> st = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == ',') continue;
            if (c != ')') st.push(c);
            else {
                Set<Character> set = new HashSet<>();
                while (st.peek() != '(') set.add(st.pop());
                st.pop();
                char op = st.pop();
                if (op == '!') st.push(set.contains('t') ? 'f' : 't');
                else if (op == '&') st.push(set.contains('f') ? 'f' : 't');
                else st.push(set.contains('t') ? 't' : 'f');
            }
        }
        return st.pop() == 't';
    }
}
public class Stack_Hard_1106_Parsing_A_Boolean_Expression {
    public static void main(String[] args) {
        System.out.println(new Solution1106().parseBoolExpr("|(&(t,f,t),!(t))"));

    }
}
