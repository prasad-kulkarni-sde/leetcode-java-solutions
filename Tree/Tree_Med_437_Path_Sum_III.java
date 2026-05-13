package Tree;

import java.util.ArrayDeque;
import java.util.Queue;

class Solution437 {
    public void solve(TreeNode root,int target,Queue<TreeNode>queue,int[]arr){
        if(root==null)return;

        while(target<arr[1]){
            arr[1]-=queue.poll().val;
        }
        if(target==arr[1])arr[0]+=1;

        queue.add(root);
        arr[1]+=queue.peek().val;

        solve(root.left,target,queue,arr);
        solve(root.right,target,queue,arr);

        queue.poll();
    }
    public int pathSum(TreeNode root, int target) {
        Queue<TreeNode> queue= new ArrayDeque<>();
        int[]arr=new int[2];
        solve(root,target,queue,arr);
        return arr[0];


    }
}
public class Tree_Med_437_Path_Sum_III {
    public static void main(String[] args) {

    }
}
