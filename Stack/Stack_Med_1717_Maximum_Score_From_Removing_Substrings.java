package Stack;
class Solution1717 {
    public int maximumGain(String s, int x, int y) {
        String more= x>=y? "ab" : "ba";
        String less= more.equals("ab") ? "ba" : "ab";

        StringBuilder a= new StringBuilder(s);
        int gain=0;

        while(true){
            int index= a.indexOf(more)==-1 ? a.indexOf(less):a.indexOf(more);
            if(index==-1)break;

            a.delete(index,index+2);
            if (a.substring(index,index+2).equals("ab"))gain+=x;
            else gain+=y;


        }
        return gain;

    }
}
public class Stack_Med_1717_Maximum_Score_From_Removing_Substrings {
    public static void main(String[] args) {

    }
}
