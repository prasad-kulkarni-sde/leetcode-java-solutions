package Tree;



import java.util.*;

class Solution863 {
    public void findParent(TreeNode root,TreeNode target,Map<TreeNode,TreeNode> map) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            TreeNode current = queue.poll();
            if (current.left != null) {
                map.put(current.left, current);
                queue.offer(current.left);
            }
            if (current.right != null) {
                map.put(current.right, current);
                queue.offer(current.right);
            }
        }
    }
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        List<Integer> list= new ArrayList<>();
        Map<TreeNode,TreeNode> map= new HashMap<>();
        findParent(root,target,map);
        Queue<TreeNode> queue = new LinkedList<>();
        Map<TreeNode,Boolean> visited= new HashMap<>();
        queue.offer(target);
        visited.put(target,true);
        int distance=0;


        while(!queue.isEmpty()){
            int size= queue.size();
            if(distance==k)break;
            distance++;
            for (int i = 0; i < size; i++) {
                TreeNode current= queue.poll();
                if(current.left!=null && visited.get(current.left)==null){
                    queue.offer(current.left);
                    visited.put(current.left,true);
                }
                if(current.right!=null && visited.get(current.right)==null){
                    queue.offer(current.right);
                    visited.put(current.right,true);
                }
                if(map.get(current)!=null && visited.get(map.get(current))==null){
                    queue.offer(map.get(current));
                    visited.put(map.get(current),true);
                }

            }

        }
        while (!queue.isEmpty()){
            TreeNode current= queue.poll();
            list.add(current.val);
        }
        return list;


    }
}
public class Tree_Med_863_All_Nodes_Distance_K_in_Binary_Tree {
    public static void main(String[] args) {

    }
}
