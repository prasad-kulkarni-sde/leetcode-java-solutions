package Design;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class MinStack {
    public int min=Integer.MAX_VALUE;
    Stack<Integer> stack= new Stack<>();
    public MinStack() {

    }

    public void push(int val) {
        stack.push(val);
        min=Math.min(min,val);
    }

    public void pop() {
        if(stack.peek()==min){
            min=Integer.MAX_VALUE;
            for(int i=0;i<stack.size()-1;i++){
                min=Math.min(stack.get(i),min);
            }
        }
        stack.pop();

    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return min;

    }
}


public class Design_Med_155_Min_Stack {
    public static void main(String[] args) {

    }
}
