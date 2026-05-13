package Strings;

/*Given a valid parentheses string s, return the nesting depth of s. The nesting depth is the maximum number of nested parentheses.

 I did it on my own */
class Solution1614 {
    public int maxDepth(String s) {
        int max=0;
        int count=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                count++;
            }
            else if(s.charAt(i)==')'){
                count--;
            }
            if(max<count){
                max=count;
            }

        }
        return max;
    }
}
public class Strings_1614_Maximum_Nesting_Depth_of_the_Parentheses {
    public static void main(String[] args) {
        String s = "(1+(2*3)+((8)/4))+1";
        Solution1614 sol= new Solution1614();
        System.out.println(sol.maxDepth(s));

    }
}
