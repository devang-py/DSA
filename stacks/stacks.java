import java.util.*;

public class stacks{

    public static void BottomPush(Stack<Integer> s ,int data){
        //base case----
        if(s.isEmpty()){
            s.push(data);
            return;
        }
        //recursive step----
        int val =  s.pop();
        BottomPush(s, data);
        //bactrack step -----
        s.push(val);
    }

    //reverse a string 
    public static String Revesestr(String str){
        Stack<Character> s = new Stack<>();
        int idx =0 ;

        while(idx<str.length()){
            s.push(str.charAt(idx++));
        }

        StringBuilder sb = new StringBuilder("");

        while(!s.isEmpty()){
            sb.append( s.pop());
        }
        return sb.toString();
    }

    public static void revStack(Stack<Integer> s){
        //base case ---
        if(s.isEmpty()){
            return ;
        }
        //recursive part---
        int val = s.pop();
        revStack(s);
        //backtrack part---
        BottomPush(s,val);
    }
    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);

        // revStack(s);

        System.out.println(s.peek());

    }
}