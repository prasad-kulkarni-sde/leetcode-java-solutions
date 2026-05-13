package Tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

class Solution515 {
    public List<Integer> largestValues(TreeNode root) {
        if(root==null)return new ArrayList();
        List<Integer>list= new ArrayList<>();
        Queue<TreeNode> queue= new ArrayDeque<>();
        queue.offer(root);
        list.add(root.val);
        while(!queue.isEmpty()){
            int size= queue.size();
            int max= Integer.MIN_VALUE;
            boolean flag=false;
            for(int i=0;i<size;i++){
                TreeNode current= queue.poll();
                if(current.left!=null){
                    max=Math.max(current.left.val,max);
                    queue.offer(current.left);
                    flag=true;
                }
                if(current.right!=null){
                    max=Math.max(current.right.val,max);
                    queue.offer(current.right);
                    flag=true;
                }

            }
            if(flag)list.add(max);
        }
        return list;

    }
}
public class Tree_Med_515_Find_Largest_Value_in_Each_Tree_Row {
    public static void main(String[] args) {

    }
}
