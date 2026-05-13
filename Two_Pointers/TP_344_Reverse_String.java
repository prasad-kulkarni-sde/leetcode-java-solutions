package Two_Pointers;
/*OMO*/
class Solution344 {
    public char [] reverseString(char[] s) {
        int r= s.length-1;
        for(int i=0;i<r;i++){
            char temp =s[i];
            s[i]=s[r];
            s[r]=temp;
            r--;
        }
        return s;
    }
}
public class TP_344_Reverse_String {
    public static void main(String[] args) {
        char []ch=  {'h','e','l','l','o'};
        char[]ch2= new Solution344().reverseString(ch);
        for(char i: ch2) System.out.print(i+" ");

    }
}
