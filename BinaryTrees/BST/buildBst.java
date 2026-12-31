package BST;

import java.util.ArrayList;

public class buildBst {
    static class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }

    //buil the bst 
    public static Node insert(Node root , int val){
        if(root == null){
            root = new Node(val);
            return root;
        }

        if(root.data > val){
            root.left = insert(root.left , val);
        }else{
            root.right = insert(root.right , val);
        }

        return root;
    }

    //search in the tree
    public static boolean Search(Node root , int key){
        if(root == null){
            return false;
        }
        if(root.data == key){
            return true;
        }

        if(root.data>key){
            return Search(root.left , key);
        }else{
            return Search(root.right ,key);
        }
    }

    //inorder successor for delete case 3
    public static Node findInorderSuccesor(Node root){
        
        while(root.left !=null){
            root=root.left;
        }
        return root;
    }

    //delete the node 
    public static Node delete(Node root , int val){
        if(root.data<val){
            root.right = delete(root.right, val);
        }else if(root.data>val){
            root.left = delete(root.left, val);
        }else{//voila we found the node
            //case 1----
            if(root.left ==null && root.right ==null){
                return null;
            }
            //case 2----
            if(root.left == null){
                return root.right;
            }
            if(root.right ==null){
                return root.left;
            }

            // case 3----
            Node IS = findInorderSuccesor(root.right);
            root.data  = IS.data;
            delete(root.right , IS.data);
        }
        return root;
    }

    //print in range ----------

    public static void printInRang(Node root , int k1 , int k2){
        if(root== null){
            return;
        }

        if(k1<=root.data && k2>=root.data){
            printInRang(root.left, k1, k2);
            System.out.print(root.data + " ");
            printInRang(root.right, k1, k2);
        }
        else if(root.data<k1){
            printInRang(root.left, k1, k2);
        }else{
            printInRang(root.right, k1, k2);
        }
        
    }

    //root to leaf 
    public static void printroot2leaf(Node root, ArrayList<Integer> path){
        //base case 
        if(root == null){
            return;
        }

        path.add(root.data);

        if(root.left ==null && root.right==null){
            System.out.println(path);
            System.out.println();
        }
        printroot2leaf(root.left, path);
        printroot2leaf(root.right, path);
        path.remove(path.size()-1);
    }

    //validbst

    public static boolean validBST(Node root , Node min , Node max){
        if(root==null){
            return true;
        }

        if(min!=null && root.data<= min.data){//min value in right tree is less than the root- RST consists values greater thna root
            return false;
        }
        if(max!=null && root.data>=max.data){//max value in left tree is greater than root-LST consist values less than root
            return false;
        }

        return validBST(root.left, min, root) 
               && validBST(root.right,root, max);
    }

    //mirror bst
    public static Node mirrorBST(Node root){

        //base case
        if(root==null){
            return root;
        }

        Node leftMirror=mirrorBST(root.left);
        Node rightMirror=mirrorBST(root.right);

        root.left=rightMirror;
        root.right=leftMirror;

        return root;
    }

    //create balanced tree
    public static Node balancedTree(Node root , int[] values , int si , int ei){
        if(si == ei){
            return new Node(values[si]);
        }

        int mid = ei + (si-ei)/2;
        root = new Node(values[mid]);
        root.left = balancedTree(root , values , si , mid-1);
        root.right=balancedTree(root, values, mid+1, ei);

        return root;
        
    }
    //inorder traversal 
    public static void inOrder(Node root){
        if(root == null){
            return ;
        }

        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right); 
    }

    public static void main(String args[]){
        // int values[] = {
        //     5,1,3,4,2,7
        // };

        // int print[] = {8,5,3,1,4,6,10,11,14};
        // Node root=null;
        // ArrayList<Integer> path = new ArrayList<>();

        // for(int i=0 ; i<print.length ; i++){
        //     root= insert(root , print[i]);
        // }
        // inOrder(root);
        // mirrorBST(root);
        // System.out.println();

        int values[] = {3,5,6,8,10,11,12};
        Node root = balancedTree(null, values, 0, values.length-1);
        inOrder(root);

        // System.out.println(validBST(root,null,null));
        
    }
}
