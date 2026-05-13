package Tree;
class Solution100 {
    public boolean isSameTree(TreeNode p, TreeNode q) {

        if(p==null && q==null) return true;

        if(p==null || q==null) return false;


        if(p.val!=q.val) return false;


        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);


    }
}
public class Tree_100_Same_Tree {
    public static void main(String[] args) {

    }
}

/***my soln

class Solution {
    public void solve(TreeNode p,List<Integer>list){
        if(p==null){
            list.add(null);
            return;
        }
        list.add(p.val);
        solve(p.left,list);

        solve(p.right,list);
    }
    public boolean isSameTree(TreeNode p, TreeNode q) {
        List<Integer>list= new ArrayList<>();
        List<Integer>list1= new ArrayList<>();
        solve(p,list);
        solve(q,list1);
        System.out.println(list);
        System.out.println(list1);
        return list.equals(list1);


    }
}

**/