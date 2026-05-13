package Strings;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Solution2785 {
    public String sortVowels(String s) {
        List<Character> list= new ArrayList<>();
        char[]ch= s.toCharArray();
        for(char c:ch){
            if(c=='A'||c=='E'||c=='I'||c=='O'||c=='U'||c=='a'||c=='e'||c=='i'||c=='o'||c=='u')list.add(c);
        }
        Collections.sort(list);
        int index=0;
        for(int i=0;i<ch.length;i++){
            char c= ch[i];
            if(c=='A'||c=='E'||c=='I'||c=='O'||c=='U'||c=='a'||c=='e'||c=='i'||c=='o'||c=='u'){
                ch[i]=list.get(index++);
            }
        }
        return String.valueOf(ch);


    }
}
public class Strings_Med_2785_Sort_Vowels_in_a_String {
    public static void main(String[] args) {
        System.out.println(new Solution2785().sortVowels("lEetcOde"));
    }
}