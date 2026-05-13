package Stack;

import java.util.Stack;

class Solution3746 {
    public int minLengthAfterRemovals(String s) {
        StringBuilder ans= new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(!ans.isEmpty() && ch!= ans.charAt(ans.length()-1)) ans.deleteCharAt(ans.length()-1);
            else ans.append(ch);
        }
        return ans.length();

    }
}
public class Stack_Med_3746_Minimum_String_Length_After_Balanced_Removals {
    public static void main(String[] args) {
        System.out.println(new Solution3746().minLengthAfterRemovals("ababaaab"));

    }
}

/*class Solution3746 {
 public int minLengthAfterRemovals(String s) {
 Stack<Character>stack= new Stack<>();
 for(int i=0;i<s.length();i++){
 char ch = s.charAt(i);
 if(!stack.isEmpty() && ch!= stack.peek())    stack.pop();
 else stack.push(ch);
 }
 return stack.size();

 }
 }*/