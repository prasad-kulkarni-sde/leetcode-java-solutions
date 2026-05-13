package Stack;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class Solution20 {
    public boolean isValid(String s) {
        Stack<Character> stack= new Stack<>();
        List<Integer>list= new ArrayList<>();

        System.out.println(list);
        for(int i=0;i<s.length();i++){
            char ch= s.charAt(i);

            if(ch=='('||ch=='['||ch=='{')stack.push(ch);
            else{
                if(stack.isEmpty())return false;
                char top= stack.peek();
                if((top=='(' && ch!=')') ||
                        (top=='[' && ch!=']') ||
                        (top=='{' && ch !='}')) return false;
                else{
                    stack.pop();
                }
            }
        }
        return stack.isEmpty();


    }
}
public class Stack_20_Valid_Parentheses {
    public static void main(String[] args) {
        System.out.println(new Solution20().isValid("(){()}"));

    }
}
