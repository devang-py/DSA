import java.util.LinkedList;
import java.util.Queue;

public class identical {

    static class Node {
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }

    static class BinaryTree{
        static int Idx=-1;
        public static Node BuildTree(int nodes[]){
            Idx++;
            if(nodes[Idx] == -1){
                return null;
            }
            Node newnode = new Node(nodes[Idx]);
            newnode.left = BuildTree(nodes);
            newnode.right = BuildTree(nodes);
            return newnode;
        }
    }



    public static Boolean isIdentical1(Node root, Node subroot){
        if(root == null && subroot == null){
            return true;
        }
        else if(root == null || subroot == null || root.data != subroot.data){
            return false;
        }

        Boolean left = isIdentical1(root.left , subroot.left);
        Boolean right = isIdentical1(root.right , subroot.right);

        return left && right;
    };

    public static Boolean isIdentical(Node root, Node subroot){
        if(root == null && subroot == null){
            return true;
        }
        else if(root == null || subroot == null || root.data != subroot.data){
            return false;
        }
        if(!isIdentical(root.left , subroot.left)){
            return false;   
        }
        if(!isIdentical(root.right , subroot.right)){
            return false;   
        }

        return false;
    };

    public static Boolean isSubtree(Node root, Node subroot){
        if(root == null){
            return false;
        }
        if(root.data == subroot.data){
            if(isIdentical(root, subroot)){
                return true;
            }
        }
        return isSubtree(root.left, subroot) || isSubtree(root.right, subroot);
    };


    public static void main(String[] args) {
        int[] nodes = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        
        Node root2 = new Node(2);
        root2.left = new Node(4);
        root2.right = new Node(5);
        /*
        the above tree is subtree of main 
                2
               / \
              4   5
        The above array represents the following binary tree:
                1
               / \
              2   3
             / \   \
            4   5   6
        */

        Node root = BinaryTree.BuildTree(nodes);
    }    
}
