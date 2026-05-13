package Strings;
/*
* Given a sentence that consists of some words separated by a single space, and a searchWord, check if searchWord is a prefix of any word in sentence.

Return the index of the word in sentence (1-indexed) where searchWord is a prefix of this word. If searchWord is a prefix of more than one word, return the index of the first word (minimum index). If there is no such word return -1.

A prefix of a string s is any leading contiguous substring of s.
*
* OMO*/
class Solution1455 {
    public int isPrefixOfWord(String sentence, String searchWord) {
        String[] str= sentence.split(" ");
        int count=-1;
        for (int i = 0; i < str.length; i++) {
            if (str[i].startsWith(searchWord)){ count=i+1;break;}
        }
        return count;

    }
}
public class String_1455_Check_If_a_Word_Occurs_As_a_Prefix_of_Any_Word_in_a_Sentence {
    public static void main(String[] args) {
        String sentence = "i love eating burger", searchWord = "burg";
        System.out.println(new Solution1455().isPrefixOfWord(sentence,searchWord));

    }
}
