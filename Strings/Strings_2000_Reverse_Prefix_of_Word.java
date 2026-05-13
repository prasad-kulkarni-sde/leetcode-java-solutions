package Strings;
/**Given a 0-indexed string word and a character ch, reverse the segment of word that starts at index 0 and ends at the index of the first occurrence of ch (inclusive). If the character ch does not exist in word, do nothing.

 For example, if word = "abcdefd" and ch = "d", then you should reverse the segment that starts at 0 and ends at 3 (inclusive). The resulting string will be "dcbaefd".
 Return the resulting string.

 I did it on my own */
class Solution2000 {
    public String reversePrefix(String word, char ch) {
        int index= word.indexOf(ch);
        return new StringBuilder(word.substring(0,index+1)).reverse() +word.substring(index+1,word.length()+1);
    }
}
public class Strings_2000_Reverse_Prefix_of_Word {
    public static void main(String[] args) {
        Solution2000 sol= new Solution2000();
        String word = "abcdefd";
        char  ch = 'd';
        System.out.println(sol.reversePrefix(word,ch));
    }
}
/*

1st solution by me

//        for (int i = 0; i < word.length(); i++) {
//            b.append(word.charAt(i));
//            if (word.charAt(i)==ch && count==0){
//                b= new StringBuilder(b).reverse();
//                count++;
//            }
//
//        }



2nd Optimal solution by me
*
* class Solution {
    public String reversePrefix(String word, char ch) {
        int index= word.indexOf(ch);
        String c= word.substring(0,index+1);
        StringBuilder b= new StringBuilder(c).reverse();
        return b + word.substring(index+1,word.length());;
    }
}*/