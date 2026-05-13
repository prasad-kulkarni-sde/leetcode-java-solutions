package  Strings;
/*Given a string s, reverse the order of characters in each word within a sentence while still preserving whitespace and initial word order.
*
* Did it using chatGPT */
class Solution557 {
    public String reverseWords(String s) {
        StringBuilder word = new StringBuilder();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch != ' ') {
                word.append(ch);  // build current word
            }

            if (ch == ' ' || i == s.length() - 1) {
                // reverse current word
                result.append(word.reverse());
                word.setLength(0); // clear word builder

                if (ch == ' ') {
                    result.append(' '); // add back the space
                }
            }
        }

        return result.toString();
    }
}

    public class Strings_557_Reverse_Words_in_a_String_III {
    public static void main(String[] args) {
            String s = "Let's take LeetCode contest";
            Solution557 sol= new Solution557();
        System.out.println(sol.reverseWords(s));
    }
}
/*class Solution {
    public String reverseWords(String s) {
        String[] words = s.split(" ");
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            result.append(new StringBuilder(words[i]).reverse());
            if (i < words.length - 1) {
                result.append(" ");
            }
        }
        return result.toString();
    }
}*/