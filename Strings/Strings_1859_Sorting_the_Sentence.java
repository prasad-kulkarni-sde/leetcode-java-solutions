package Strings;
class Solution1859 {
    public String sortSentence(String s) {
        String []a= s.split(" ");
        String[]b= new String[a.length];
        for (int i = 0; i < a.length; i++) {
            int itr= Integer.parseInt(String.valueOf(a[i].charAt(a[i].length()-1)));
            b[itr-1]=a[i];
        }
        StringBuilder c= new StringBuilder();
        for (int i = 0; i < b.length; i++) {

            c.append(b[i], 0, b[i].length()-1);
            if (i!=b.length-1) c.append(" ");
        }
        return String.valueOf(c);
    }
}
public class Strings_1859_Sorting_the_Sentence {
    public static void main(String[] args) {
        String  s = "is2 sentence4 This1 a3";
        System.out.println(new Solution1859().sortSentence(s));

    }
}
