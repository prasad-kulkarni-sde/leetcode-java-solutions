package Strings;
class Solution3823 {
    public String reverseByType(String s) {
        int count=0,cnt=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if((ch-'a')<26 && (ch-'a')>=0)count++;
            else cnt++;
        }
        char[]alpha =new char[count];
        char[]spc =new char[cnt];
        int l=0,m=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if((ch-'a')<26 && (ch-'a')>=0)alpha[l++]=ch;
            else spc[m++]=ch;
        }
        int p=alpha.length-1;
        int q= spc.length-1;

        char []ch= s.toCharArray();
        for(int i=0;i<ch.length;i++){
            if((ch[i]-'a')<26 && (ch[i]-'a')>=0){
                ch[i]=alpha[p--];
            }
            else ch[i]=spc[q--];

        }
        return String.valueOf(ch);

    }
}
public class Strings_3823_Reverse_Letters_Then_Special_Characters_in_a_String {
    public static void main(String[] args) {
        System.out.println(new Solution3823().reverseByType(")ebc#da@f("));

    }
}
