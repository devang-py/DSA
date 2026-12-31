import java.util.*;
//this file contains the solution of histogram problem too 
public class duplicatePara{

    public static int histogram(int[] arr){
        int n=arr.length;
        Stack<Integer> s = new Stack<>();
        s.push(1*arr[0]);
        for(int i=1 ;i<n ;i++){
            int area = 1*arr[i];
            if(s.peek()<area){
                while(!s.isEmpty() && area>s.peek()){
                    s.pop();
                }
                s.push(area);
            }
        }

        return s.peek();
    }

    
    public static boolean IsDuplicate(String str){
        Stack<Character> s = new Stack<>();
        
        for(int i=0; i<str.length(); i++ ){
            s.push(str.charAt(i));
            if(s.peek() == ')'){
                s.pop();
                int count=0;
                while(s.peek()!= '('){
                    s.pop();
                    count++;
                }
                s.pop();
                if(count<1){
                    return true;
                }
            }
        }

        return false;
    }
    public static void main(String[] args) {
        String str = "(((a+b) + (c+d)))";
        // System.out.println(IsDuplicate(str));
        int[] heights = {2,1,5,6,2,3};
        System.out.println(histogram(heights));

    }
}