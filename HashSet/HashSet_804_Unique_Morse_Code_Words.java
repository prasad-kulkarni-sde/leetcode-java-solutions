package HashSet;

import java.util.HashSet;
import java.util.Set;

class Solution804 {
    public int uniqueMorseRepresentations(String[] words) {
        String []morse= {".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};
        String a="";
        Set<String> set= new HashSet<>();
        for(int i=0;i<words.length;i++){
            for(int j=0;j<words[i].length();j++){
                char ch= words[i].charAt(j);
                a+=morse[ch-'a'];
            }
            set.add(a);
            a="";
        }
        return set.size();

    }
}
public class HashSet_804_Unique_Morse_Code_Words {
    public static void main(String[] args) {
        String []words = {"gin","zen","gig","msg"};
        System.out.println(new Solution804().uniqueMorseRepresentations(words));

    }
}

/*
optimal solution

 class Solution {
     String[] letter = new String[]{".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};
    private String transform(String w){
        StringBuilder sb = new StringBuilder();

        for(char c : w.toCharArray()){
            sb.append(letter[c-'a']);
        }

        return sb.toString();
    }
    public int uniqueMorseRepresentations(String[] words) {

        Set<String> set = new HashSet<>();

        for(String w : words){
            set.add(transform(w));
        }

        return set.size();
    }
}*/