package Stack;
class Solution1910 {
    public String removeOccurrences(String s, String part) {
        StringBuilder a= new StringBuilder(s);
        int n= part.length();
        for (int i = 0; i < a.length(); i++) {
            if (a.substring(i).startsWith(part)){
                a.delete(i,i+n);
                i=-1;
            }
        }

        return String.valueOf(a);

    }
}
public class Stack_Med_1910_Remove_All_Occurrences_of_a_Substring {
    public static void main(String[] args) {
        System.out.println(new Solution1910().removeOccurrences("axxxxyyyyb","xy"));

    }
}
/*class Solution {
    public String removeOccurrences(String s, String part) {
        StringBuilder str=new StringBuilder(s);
        int len=part.length();
        while(true){
            int index=str.indexOf(part);
            if(index==-1){
                break;
            }
            str.delete(index,index+len);
        }
        return str.toString();
    }
}*/