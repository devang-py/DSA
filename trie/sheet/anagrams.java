package sheet;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class anagrams {
    static class Node{
        Node[] children = new Node[26];
        boolean eow=false;
        List<String> data = new ArrayList<>();

        Node(){
            for(int i=0 ; i<26; i++){
                children[i]=null;
            }
        }
    }

    public static Node root = new Node();
    public static List<List<String>>ans = new ArrayList<>(new ArrayList<>());


    public static void insert(String word){
        char[] arr = word.toCharArray();
        Arrays.sort(arr);
        
        Node curr=root;//s-1 get the dummy node 

        for(int i=0 ; i<word.length() ; i++){
            int idx = word.charAt(i) -'a';// s-2 getthe index 
            if(curr.children[idx]==null){
                curr.children[idx] = new Node();// s-3 create if null
            }
            curr= curr.children[idx];// s-4 if not null just go ahed on that node 
        }

        // s-5 make eow true
        curr.eow=true;
        curr.data.add(word) ;
    }

    public static void dfs(Node root){
        if(root.eow){
            ans.add(root.data);
            
        }

        for(int i=0 ; i<26 ;i++){
            if(root.children[i]!=null) dfs(root.children[i]);
        }
    }

    public static void main(String[] args) {
        String[] arr ={"eat","tea","tan","ate","nat","bat"};

        for(String word : arr){
            insert(word);
        }
        
        dfs(root);
        System.out.println(ans);
    }
}
