package qs;

public class PrefixDiffApproach {
    static class Node{
        Node children[] = new Node[26];
        boolean eow=false;
        int freq;

        public Node(){
            for(int i=0 ;i<26 ;i++){
                children[i] =null;
            }
            freq=1;
        }
    }

    public static Node root = new Node();

    public static void insert(String word){
        Node curr = root;
        for(int i=0 ;i<word.length() ;i++){
            int idx= word.charAt(i) -'a';
            if(curr.children[idx] == null){
                curr.children[idx] = new Node(); 
            }else{
                curr.children[idx].freq++;
            }
            curr=curr.children[idx]; //FIXME: again u forgot to update curr dumbass
        }

        //word compeleted ---
        curr.eow= true;
    }

    public static void Prefix(Node root , String ans){
        if(root==null)
            return;

        if(root.freq==1){
            System.out.println(ans);
            return;
        }
                      //basicaslly 26 only ---
        for(int i=0 ; i<root.children.length ;i++){
            if(root.children[i] != null ){
                Prefix(root.children[i], ans+ (char)(i+'a'));//if any node exist at i get to next level
            }
        }
    }

    public static void main(String[] args) {
        String arr[] ={"zebra" , "dog" , "duck" , "dove"};
        root.freq=-1;
        for(int i=0 ;i<arr.length ; i++){
            insert(arr[i]);
        }

        Prefix(root, "");
    }
}
