package qs;

public class Prefix2 {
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

    public static boolean SearhInTrie(String sw){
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

    public static StringBuilder Prefix(String w){
        Node curr = root;
        StringBuilder sb = new StringBuilder();
        for(int i=0 ; i<w.length() ; i++){
            int idx= w.charAt(i) -'a';
            if(curr.children[idx]!=null && charsInChildren(curr.children) !=1){
                sb.append(w.charAt(i));
                curr=curr.children[idx];    //FIXME: remember to update curr
            }else{
                break; 
            }
        }
        return sb;
    }

    public static int charsInChildren(Node child[]){
        int count=0;
        for(int i=0;i<26 ;i++){
            if(child[i] != null){
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        String words[] = {"zebra" , "dog" , "duck" , "dove"};
        for(int i=0 ;i<words.length ; i++){
            BuildTrie(words[i]);
        }

        for(int i=0 ;i<words.length ; i++){
            System.out.println(Prefix(words[i]));
            
        }
    }
}
