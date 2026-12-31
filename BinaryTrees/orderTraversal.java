import java.util.*;

public class orderTraversal {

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

        public static void PreOrderTraversal(Node root){
            Node temp= root;
            if(temp == null){
                return ;
            }

            System.out.print(temp.data + " ");
            PreOrderTraversal(temp.left);
            PreOrderTraversal(temp.right);
        }

        public static void InOrderTraversal(Node root){
            Node temp= root;
            if(temp == null){
                return ;
            }
            
            PreOrderTraversal(temp.left);
            System.out.print(temp.data + " ");
            PreOrderTraversal(temp.right);
        }

        public static void PostOrderTraversal(Node root){
            Node temp= root;
            if(temp == null){
                return ;
            }

            PostOrderTraversal(temp.left);
            PostOrderTraversal(temp.right);
            System.out.print(temp.data + " ");
        }

        public static void LevelOrder(Node root){
            Queue<Node> q = new LinkedList<>();
            q.add(root);
            q.add(null);
            while(!q.isEmpty()){
                Node currnode = q.remove();
                if(currnode == null){
                    System.out.println();
                    if(q.isEmpty()){
                        break;
                    }else{
                        q.add(null);
                    }
                }else{
                    System.out.println(currnode.data + " ");
                    if(currnode.left != null){
                        q.add(currnode.left);
                    }
                    if(currnode.right != null){
                        q.add(currnode.right);
                    }
                }
            }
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

    public static int height=0;
    public static int maxh=0;
    public static void MyLogicHeight(Node root){
        if(root== null){
            maxh = Math.max(height,maxh);
            return;
        }


        height++;
        MyLogicHeight(root.left);
        MyLogicHeight(root.right);
        height--;

    }

    public static int Count(Node root){
        if(root == null){
            return 0;
        }
        int lc= Count(root.left);
        int rc = Count(root.right);
        return lc+rc+1;
    }

    public static int SumOfNodes(Node root){
        if(root == null){
            return 0;
        }

        int ls= SumOfNodes(root.left);
        int rs = SumOfNodes(root.right);

        return ls + rs + root.data;
    }

    public static void main(String[] args) {
        int nodes[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1,-1};
        BinaryTree tree = new BinaryTree();
        Node root = tree.BuildTree(nodes);
        
        //  tree.PreOrderTraversal(root);
        // System.out.println(root.data);

        
        MyLogicHeight(root);
        System.out.println(maxh);
        
    }
}
