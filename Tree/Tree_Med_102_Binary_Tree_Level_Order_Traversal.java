package Tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class Solution102 {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> list= new ArrayList<>();
        TreeNode temp=root;
        if(root==null)return list;

        int flag=0;
        Queue<TreeNode> deque= new LinkedList<>();
        deque.add(temp);
        while(!deque.isEmpty()){
            int size= deque.size();
            List<Integer>list1= new ArrayList<>();
            for(int i=0;i<size;i++){
                if(flag==0) {
                    if (deque.peek().left != null) deque.add(deque.peek().left);
                    if (deque.peek().right != null) deque.add(deque.peek().right);
                    flag=1;
                }
                else{

                    if (deque.peek().right != null) deque.add(deque.peek().right);
                    if (deque.peek().left != null) deque.add(deque.peek().left);
                    flag=0;

                }
                    list1.add(deque.poll().val);
            }
            list.add(list1);
        }
        return list;



    }
}
public class Tree_Med_102_Binary_Tree_Level_Order_Traversal {
    public static void main(String[] args) {

    }
}
