package Strings;
/*
* youtube video */
class Solution345 {
    public boolean is_it(char ch){
        if (ch=='a'||ch=='U'||ch=='O'||ch=='I'||ch=='E'||ch=='A'||ch=='u'||ch=='o'||ch=='i'||ch=='e') return false;
        return true;
    }
    public String reverseVowels(String s) {
        int l= 0,r=s.length()-1;
        char []ch=s.toCharArray();

        while(l<r){
            if (is_it(ch[l]))l++;
            else if (is_it(ch[r]))r--;
            else {
                char temp= ch[l];
                ch[l]=ch[r];
                ch[r]=temp;
                l++;
                r--;
            }
        }
        return String.valueOf(ch);
    }
}
public class Strings_345_Reverse_Vowels_of_a_String {
    public static void main(String[] args) {
         String s = "IceCreAm";
        System.out.println(new Solution345().reverseVowels(s));
    }
}
