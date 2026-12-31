package qs;

import java.util.List;

public class wordBreak {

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

    public static boolean wordBreak(String key){
        if(key.length() ==0){
            return true;
        }                 // key.substring(beq idx , end idx )            
        for(int i=1 ; i< key.length() ;i++){//end idx is exclusive 0,1 --> 0 idx str
            if(SearhInTrie(key.substring(0,i)) &&
                wordBreak(key.substring(i))){
                    return true;
                }
        }

        return false;
    }
    public static void main(String[] args) {
        String words[] = {"i" ,"like", "sam" ,"samsung" ,"mobile" ,"ice"};
        for(int i=0 ;i<words.length ; i++){
            BuildTrie(words[i]);
        }

        String key = "ilikesamsung";
        
    }
}
