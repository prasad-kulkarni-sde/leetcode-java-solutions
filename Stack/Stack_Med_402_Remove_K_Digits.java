package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

class Solution402 {
    public String removeKdigits(String num, int k) {

        int n=num.length();
        if(n==k)return "0";

        Deque<Character> stack= new ArrayDeque<>();


        for(int i=0;i<n;i++){
            char ch= num.charAt(i);
            while(!stack.isEmpty() && (stack.peek()-'0')>(ch-'0') && k>0){
                stack.pop();
                k--;
            }
            stack.push(ch);
        }
        StringBuilder a= new StringBuilder();
        while(k>0){stack.pop();k--;}
        if(stack.isEmpty())return "0";
        while(!stack.isEmpty()) a.append(stack.pop());
        a.reverse();
        while(String.valueOf(a).startsWith("0"))a.deleteCharAt(0);
        return String.valueOf(a).isEmpty() ? "0" : String.valueOf(a);


    }
}
public class Stack_Med_402_Remove_K_Digits {
    public static void main(String[] args) {
        System.out.println(new Solution402().removeKdigits("159212",2));

    }
}
