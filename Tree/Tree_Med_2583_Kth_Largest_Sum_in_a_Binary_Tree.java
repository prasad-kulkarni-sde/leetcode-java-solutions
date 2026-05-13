package Tree;

import java.util.*;

class Solution2583 {
    public long kthLargestLevelSum(TreeNode root, int k) {
        Queue<TreeNode> queue= new ArrayDeque<>();
        List<Long> list= new ArrayList<>();
        queue.offer(root);
        list.add((long)root.val);
        while(!queue.isEmpty()){
            int size= queue.size();
            Long sum=0L;
            for(int i=0;i<size;i++){
                TreeNode current= queue.poll();
                if(current.left!=null){
                    queue.offer(current.left);
                    sum+=current.left.val;
                }
                if(current.right!=null){
                    queue.offer(current.right);
                    sum+=current.right.val;
                }
            }
            if(sum!=0)list.add(sum);



        }
        if(list.size()<k)return -1;
        Collections.sort(list);
        return list.get(list.size()-k);

    }
}
public class Tree_Med_2583_Kth_Largest_Sum_in_a_Binary_Tree {
    public static void main(String[] args) {

    }
}
