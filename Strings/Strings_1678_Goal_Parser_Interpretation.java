/*You own a Goal Parser that can interpret a string command. The command consists of an alphabet of "G", "()" and/or "(al)" in some order. The Goal Parser will interpret "G" as the string "G", "()" as the string "o", and "(al)" as the string "al". The interpreted strings are then concatenated in the original order.

Given the string command, return the Goal Parser's interpretation of command.

I did it on my own and with the help of IDE
 */

package Strings;
class Solution1678 {
    public String interpret(String command) {
        StringBuilder output = new StringBuilder();
        for(int i=0;i<command.length();i++){
            if(command.charAt(i)=='G'){
                output.append("G");
            }
            else if(command.charAt(i)=='(' && command.charAt(i+1)== ')'){
                output.append("o");
                i++;
            }
            else if(command.charAt(i)=='(' && command.charAt(i+1)== 'a'){
                output.append("al");
                i+=3;
            }
        }
        return output.toString();
    }
}
public class Strings_1678_Goal_Parser_Interpretation {
    public static void main(String[] args) {
        String command = "G()(al)";
        Solution1678 sol= new Solution1678();
        System.out.println(sol.interpret(command));

    }
}
