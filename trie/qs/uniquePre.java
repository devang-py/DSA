package qs;

public class uniquePre {

    static class Node{
        Node children[] = new Node[26];
        boolean eow=false;

        Node(){
            for(int i=0 ; i<26; i++){
                children[i]=null;
            }
        }
    }

    public static Node root = new Node();

    public static void BuildTrie( String word){
        Node curr  = root;//s-1 take the root 

        for(int level=0 ;level<word.length() ;level++){  //s-2 : take the char at every idx 
            int idx = word.charAt(level) - 'a';
            if(curr.children[idx] == null){        //s-3: check if it exist then just onto next level 
                curr.children[idx] = new Node();   //  or if doesnt exist then create new 
            }
            curr = curr.children[idx];
        }

        curr.eow= true;   // s-4 : at the end make endofword true -- word ends here 
    }

    public static boolean Searh(String sw){
        Node curr  = root;
        for(int level=0 ;level<sw.length() ;level++){   
            int idx = sw.charAt(level) - 'a';
            if(curr.children[idx] == null){
                return false;
            }
            curr= curr.children[idx];
        }
        return curr.eow ==true;
    }

    public static int countNode(Node root){
       
        if(root == null){
            return 0; 
        }
        int count =0;
        for(int i=0 ; i<26 ; i++){
            if(root.children[i] != null){
                count += countNode(root.children[i]);
            }
        }

        return count+1;
    }
    public static void main(String[] args) {
        String str = "ababa";

        //suffix ->  insert in trie 
        for(int i=0 ; i<str.length() ; i++){
            String suffix = str.substring(i);
            BuildTrie(suffix);
        }

        System.out.println(countNode(root));
    }
}
