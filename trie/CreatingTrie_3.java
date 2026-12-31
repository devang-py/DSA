public class CreatingTrie_3 {

    static class Node{
        Node[] children;
        boolean eow=false;

        Node(){
            for(int i=0 ;1<26; i++){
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

    
    public static void main(String[] args) {
        String words[] = {"the" , "a" , "there", "their", "any", "thee"};
        for(String word : words){
            BuildTrie(word);
        }
        
    }


}
