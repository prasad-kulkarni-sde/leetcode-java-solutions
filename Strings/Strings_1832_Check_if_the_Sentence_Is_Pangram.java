package Strings;
/*A pangram is a sentence where every letter of the English alphabet appears at least once.

Given a string sentence containing only lowercase English letters, return true if sentence is a pangram, or false otherwise.


Did it on my own and with a little help of chatGpt
*/
class Solution1832 {
    public boolean checkIfPangram(String sentence) {
        if(sentence.length()<26){
            return false;
        }
        char[] alphabet = new char[26];

        for (int i = 0; i < 26; i++) {
            alphabet[i] = (char) ('a' + i);
        }
        int index=0;
        for(int i=0;i<sentence.length();i++){
            if(sentence.indexOf(alphabet[index++])==-1){
                return false;
            }
            if (index>=26){
                return true;
            }
        }
        return true;

    }
}
public class Strings_1832_Check_if_the_Sentence_Is_Pangram {
    public static void main(String[] args) {
      String sentence = "thequickbrownfoxjumpsoverthelazydog";
      Solution1832 sol= new Solution1832();
        System.out.println(sol.checkIfPangram(sentence));
    }
}
