package Stack;
class Solution1111 {
    public int[] maxDepthAfterSplit(String seq) {
        int n = seq.length();
        int[] result = new int[n];
        int depth = 0;

        for (int i = 0; i < n; i++) {
            if (seq.charAt(i) == '(') {
                depth++;
                result[i] = depth % 2;
            } else {
                result[i] = depth % 2;
                depth--;
            }
        }

        return result;



    }
}
public class Stack_Med_1111_Maximum_Nesting_Depth_of_Two_Valid_Parentheses_Strings {
    public static void main(String[] args) {
        int[]arr=new Solution1111().maxDepthAfterSplit("(((()))((())))");
        for(int i:arr) System.out.print(i+" ");

    }
}
