package Tree;
class Solution606 {
    public void solve(TreeNode root,StringBuilder s){
        if(root==null)return;
        s.append(root.val).append("(");
        solve(root.left,s);
        solve(root.right,s);
        s.append(")");

    }
    public String tree2str(TreeNode root) {
        StringBuilder s= new StringBuilder();
        solve(root,s);
        System.out.println(s);
        int i=s.indexOf("()");
        while(i!=-1){

            s.delete(i,i+2);
            i=s.indexOf("()");
        }
        return String.valueOf(s);

    }
}
public class Tree_Med_606_Construct_String_from_Binary_Tree {
    public static void main(String[] args) {

    }
}
