package BST;

import Tree.TreeNode;

class Solution450 {
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null) return null;


        if(root.val == key){
            if(root.left == null) return root.right;
            if(root.right == null) return root.left;

            TreeNode node = root.right, prev = root;

            while(node.left != null){
                prev = node;
                node = node.left;
            }

            if(prev != root) {
                prev.left = node.right;
                node.right = root.right;
            }

            node.left = root.left;
            return node;
        }

        TreeNode temp = root, prev = null;

        while(temp != null && temp.val != key){
            prev = temp;
            if(key < temp.val) temp = temp.left;
            else temp = temp.right;
        }

        if(temp == null) return root;

        if(temp.left == null && temp.right == null){
            if(prev.left == temp) prev.left = null;
            else prev.right = null;
        }

        else if(temp.left == null){
            if(prev.left == temp) prev.left = temp.right;
            else prev.right = temp.right;
        }

        else{
            if(prev.left == temp) prev.left = temp.left;
            else prev.right = temp.left;

            TreeNode node = temp.left;
            while(node.right != null) node = node.right;

            node.right = temp.right;
        }

        return root;
    }
}
public class BST_Med_450_Delete_Node_in_a_BST {
    public static void main(String[] args) {

    }
}
