package Strings;
class Solution1021 {
    public String removeOuterParentheses(String s) {
        int count=0,l=0;
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch= s.charAt(i);
            if(ch=='(') count++;
            else count--;
            if(count==0){
                ans.append(s, l+1, i);
                if(i!=s.length()-1)l=i+1;
            }
        }
        return String.valueOf(ans);

    }
}
public class Strings_1021_Remove_Outermost_Parentheses {
    public static void main(String[] args) {
          String s= "(()())(())";
        System.out.println(new Solution1021().removeOuterParentheses(s));
    }
}
