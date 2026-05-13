package Tree;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class Solution107 {
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> list= new LinkedList<>();
        TreeNode temp=root;
        if(root==null)return list;
        Queue<TreeNode> deque= new LinkedList<>();
        deque.add(temp);
        while(!deque.isEmpty()){
            int size= deque.size();
            List<Integer>list1= new LinkedList<>();
            for(int i=0;i<size;i++){
                if(deque.peek().left!=null)deque.add(deque.peek().left);
                if(deque.peek().right!=null)deque.add(deque.peek().right);
                list1.add(deque.poll().val);
            }
            list.add(list1);
        }
        return list.reversed();


    }
}
public class Tree_Med_107_Binary_Tree_Level_Order_Traversal_II {
}
