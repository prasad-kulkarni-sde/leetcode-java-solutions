package Design;

import Tree.TreeNode;

import java.util.HashSet;
import java.util.Set;

class FindElements {
    TreeNode root=new TreeNode(0);
    Set<Integer> set= new HashSet<>();
    public void create(TreeNode root){
        if(root==null)return;
        if(root.left!=null){
            root.left.val = 2 * root.val + 1;
            set.add(root.left.val);
        }
        if(root.right != null){
            root.right.val = 2 * root.val + 2;
            set.add(root.right.val);
        }

        create(root.left);
        create(root.right);

    }
    public FindElements(TreeNode root) {
        this.root=root;
        root.val=0;
        set.add(0);
        create(root);
    }

    public boolean find(int target) {
        return set.contains(target);

    }
}


public class Design_Med_1261_Find_Elements_in_a_Contaminated_Binary_Tree {
    public static void main(String[] args) {

    }
}
