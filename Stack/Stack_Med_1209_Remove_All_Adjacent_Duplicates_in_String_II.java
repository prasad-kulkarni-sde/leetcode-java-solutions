package Stack;
class Solution1209 {
    public String removeDuplicates(String s, int k) {
        StringBuilder a = new StringBuilder(s);
        
        for(int i=0;i<a.length();i++){
            char ch = a.charAt(i);
            int count=0,r=i+1;
            while(count<k && r<a.length()){
                if (ch!=a.charAt(r))break;
                count++;
                r++;
            }
            if (count==k){
                a.delete(ch,r+1);
                i=-1;
            }

        }
        return String.valueOf(a);

    }
}
public class Stack_Med_1209_Remove_All_Adjacent_Duplicates_in_String_II {
    public static void main(String[] args) {

    }
}
