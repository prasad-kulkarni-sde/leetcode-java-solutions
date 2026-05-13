package Two_Pointers;
/*OMO*/
class Solution942 {
    public int[] diStringMatch(String s) {
        int i_count=0,d_count=s.length();
        int[] arr= new int[s.length()+1];
        for(int i=0;i<s.length();i++){
            char ch= s.charAt(i);
            if(ch=='I') arr[i]= i_count++;
            else arr[i]= d_count--;
        }
        arr[s.length()]= i_count;
        return arr;
    }
}
public class TP_942_DI_String_Match {
    public static void main(String[] args) {
        String s = "IDID";
        int[] arr2= new Solution942().diStringMatch(s);
        for(int i: arr2) System.out.print(i + " ");
    }
}
