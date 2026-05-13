package Strings;
/*
chatgpt-corrected-version

Given a string s, reverse the string according to the following rules:

All the characters that are not English letters remain in the same position.
All the English letters (lowercase or uppercase) should be reversed.
Return s after reversing it.
*/
class Solution917 {
    public String reverseOnlyLetters(String s) {
        char[]arr= s.toCharArray();
        int r=arr.length-1,l=0;
        while(r>l){
            if(!Character.isLetter(arr[r]) )r--;

            else if(!Character.isLetter(arr[l])) l++;
            else{
                char temp= arr[l];
                arr[l]= arr[r];
                arr[r]=temp;
                r--;
                l++;
            }
        }
        return String.valueOf(arr);

    }
}
public class Strings_917_Reverse_Only_Letters {
    public static void main(String[] args) {
        String s = "ab-cd";
        System.out.println(new Solution917().reverseOnlyLetters(s));

    }
}
