package Strings;
//OMO

class Solution2315 {
    public int countAsterisks(String s) {
        int limit=0,count=0;
        for(int i=0;i<s.length();i++){
            char ch= s.charAt(i);
            if(limit%2==0 && ch=='*') count++;
            if(ch=='|') limit++;
        }
        return count;
    }
}
public class Strings_2315_Count_Asterisks {
    public static void main(String[] args) {
        String s= "l|*e*et|c**o|*de|";
        System.out.println(new Solution2315().countAsterisks(s));

    }
}
