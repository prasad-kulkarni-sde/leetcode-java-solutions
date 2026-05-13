package Tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class Solution103 {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {

        List<List<Integer>> list= new LinkedList<>();
        TreeNode temp=root;
        if(root==null)return list;
        int flag=0;
        Queue<TreeNode> deque= new LinkedList<>();
        deque.add(temp);
        while(!deque.isEmpty()){
            int size= deque.size();
            List<Integer>list1= new LinkedList<>();
            for(int i=0;i<size;i++){

                if (deque.peek().left != null) deque.add(deque.peek().left);
                if (deque.peek().right != null) deque.add(deque.peek().right);
                list1.add(deque.poll().val);
            }
            if(flag==0){
                list.add(list1);
                flag=1;
            }
            else {
                list.add(list1.reversed());
                flag=0;
            }
        }
        return list;

    }
}
public class Tree_Med_103_Binary_Tree_Zigzag_Level_Order_Traversal {
    public static void main(String[] args) {

    }
}
