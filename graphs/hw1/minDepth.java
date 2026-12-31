package hw1;

import java.util.*;

public class minDepth {

    static class Node{
        int data;
        Node left, right;
    }

    static class qitem{
        Node node;
        int depth;

        public  qitem(Node node , int depth){
            this.node=node;
            this.depth=depth;
         }
    }

    public static int depthRoot(Node root){
        if(root == null) 
            return 0;

        Queue<qitem> q = new LinkedList<>();
        qitem qi = new qitem(root, 0);
        q.add(qi);

        while(!q.isEmpty()){
            qitem qiq= q.poll();
            Node node= qiq.node;
            int depth = qiq.depth;

            if(node.left==null && node.right ==null)
                return depth;

            if(node.right!=null){
                qiq.node = node.right;
                qiq.depth = depth+1;
                q.add(qiq);
            }

            if(node.left!= null){
                qiq.node= node.left;
                qiq.depth = depth+1;
                q.add(qiq);
            }
        }

        return 0;
    }


    public static Node newNode(int data) {
        Node temp= new Node();
        temp.data=data;
        temp.left=temp.right=null;
        return temp;
    }

    
    public static void main(String[] args) {

        // Tree: 
        //      1
      //       / \
    //        2   3
    //       / \
    //      4   5
    //    
        Node root = newNode(1);
        root.left = newNode(2);
        root.right = newNode(3);
        root.left.left = newNode(4);
        root.left.right = newNode(5);

        System.out.println(depthRoot(root));
    }
}
