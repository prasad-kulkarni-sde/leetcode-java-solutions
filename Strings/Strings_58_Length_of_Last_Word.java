package Strings;
/*OMO */
class Solution58 {

    public int lengthOfLastWord(String s) {
        int count=0;
        for(int i=s.length()-1;i>=0;i--){
            if(s.charAt(i)!=' '){
                count++;
            }
            else if(count>0 && s.charAt(i)==' ') break;
        }
        return count;

    }
}
public class Strings_58_Length_of_Last_Word {
    public static void main(String[] args) {
        String s = "Hello World";
        System.out.println(new Solution58().lengthOfLastWord(s));

    }
}
