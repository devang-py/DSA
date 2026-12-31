import java.util.*;


public class topView {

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

    static class info{
        int hd;
        Node node ;
        info(Node node, int hd){
            this.hd=hd;
            this.node=node;
        }
    }   
//---------------------------------------------------------------------
    public static void topview(Node root){
        Queue<info> q = new LinkedList<>();
        HashMap<Integer, Node> map = new HashMap<>();
        int min=0, max=0;

        q.add(new info(root, 0));
        q.add(null);

        while(!q.isEmpty()){
            info curr = q.remove();
            if(curr == null){
                if(q.isEmpty()){
                    break;
                }else{
                    q.add(null);
                }
            }

            if(!map.containsKey(curr.hd)){
                map.put(curr.hd , curr.node); 
            }

            if(curr.node.left !=null){
                q.add(new info(curr.node.left, curr.hd-1));
                //check min cause hd wiil --
                min=Math.min(min , curr.hd-1);
            }

            if(curr.node.right !=null){
                q.add(new info(curr.node.right, curr.hd+1));
                //check max cause max will ++
                max=Math.max(max , curr.hd+1);
            }

            for(int i=min ; i<=max ; i++){
                System.out.print(map.get(i).data + " ");
            }

            System.out.println();
        }
    }
//--------------------------------------------------------------------------
public static int sumtree(Node root ){
    if(root == null){
        return 0;
    }

    int lsum= sumtree(root.left);
    int rsum =  sumtree(root.right);
    
    int data = root.data;
    int newleft= root.left == null ? 0 : root.left.data;
    int newright = root.right ==null ? 0 : root.right.data;
    root.data = newright+lsum + newright + rsum;
    return data;
}

public static void preorder(Node root){
    if(root ==null){
        return;
    }

    System.out.print(root.data + " ");
    preorder(root.left);
    preorder(root.right);

}

public static void kthlevel(Node root, int k) {
    if (root == null) return;

    Queue<Node> q = new LinkedList<>();
    q.add(root);
    q.add(null);
    int level = 1;

    while (!q.isEmpty()) {
        Node curr = q.remove();
        if (curr == null) {
            if (q.isEmpty()) {
                break;               // no more levels
            } else {
                level++;
                q.add(null);
                if (level > k) break; // we've passed the desired level
            }
        } else {
            if (level == k) {
                System.out.print(curr.data + " ");
            }
            // TODO: enqueue children (only if needed, but harmless to always do) 
            if (curr.left != null)  q.add(curr.left);
            if (curr.right != null) q.add(curr.right);
        }
    }
    System.out.println();
}
//FIX: theres is error in the binary tree syntaz             
    public static void main(String[] args) {
        /*
                 1
               /  \
              2    3
             / \  / \
            4   5 6  7
        */
        Node root = new Node(1); 
        root.left= new Node(2);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right = new Node(3);
        root.right.right= new Node(7);
        root.right.left = new Node(6);

        sumtree(root);
        preorder(root);
    }    
}


