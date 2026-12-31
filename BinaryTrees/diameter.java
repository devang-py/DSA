import java.util.LinkedList;
import java.util.Queue;

public class diameter {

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

    public static int Height(Node root){
        if(root == null){
            return 0;
        }
        int lh = Height(root.left);
        int rh=Height(root.right);
        return Math.max(lh,rh)+1;
    }

    public static int diameter2(Node root){

        //the time complexity is : O(N^2)
        //because of the tc of calculating height is : N andd for diam is : N 

        if(root == null){
            return 0;
        }

        int lh= Height(root.left);
        int rh = Height(root.right);

        int ld= diameter2(root.left);
        int rd=diameter2(root.right);

        return Math.max(Math.max(ld,rd), lh+rh+1);
    }
// class for info ----------------------------------------------------------------
    static class info{
        int diam;
        int ht;
        public info(int diam, int ht){
            this.diam=diam;
            this.ht=ht;
        }
    }

//----------------------------------------------------------------------


    public static info diameter(Node root){
        if(root == null){
            return new info(0,0);
        }

        info leftinfo = diameter(root.left);
        info rightinfo = diameter(root.right);

        int diam = Math.max(Math.max(leftinfo.diam,rightinfo.diam), leftinfo.ht+rightinfo.ht+1);
        int ht = Math.max(leftinfo.ht, rightinfo.ht)+1;

        return new info(diam,ht);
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
    }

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
        System.out.println("Diameter of the binary tree is: " + diameter2(root));
    }
}
