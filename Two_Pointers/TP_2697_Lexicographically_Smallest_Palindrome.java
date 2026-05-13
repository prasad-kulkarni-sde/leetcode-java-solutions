package Two_Pointers;
// OMO
class Solution2697 {
    public String makeSmallestPalindrome(String s) {
         char[] ch = s.toCharArray();
        int l=0,r=s.length()-1;
        while(r>l){
            if(ch[l]!=ch[r]){
                if((ch[l]-'a')> (ch[r]-'a')) ch[l]=ch[r];
                else ch[r]=ch[l];
            }
            r--;
            l++;
        }
        return String.valueOf(ch);
    }
}
public class TP_2697_Lexicographically_Smallest_Palindrome {
    public static void main(String[] args) {
         String s = "egcfe";
        System.out.println(new Solution2697().makeSmallestPalindrome(s));
    }
}
