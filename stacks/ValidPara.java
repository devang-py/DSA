import java.util.*;

public class ValidPara{

    public static boolean IsValid(String str){
        Stack<Character> s = new Stack<>();
        int n= str.length();
        for(int i=0 ;i<n ;i++){
            //openings -------
            if(str.charAt(i) =='(' || str.charAt(i) =='[' || str.charAt(i) == '{'){
                s.push(str.charAt(i));
            }else{
                if(s.isEmpty()){
                    return false;
                }else if((s.peek() == '(' && str.charAt(i) ==')') ||
                        (s.peek() == '[' && str.charAt(i) ==']') ||
                        (s.peek() == '{' && str.charAt(i) =='}') ){
                            s.pop();
                }else{
                    return false;
                }
            }

        }
        return true;
    }
    public static void main(String[] args) {
        String str = "([{}])";
        boolean result =IsValid(str);
        System.out.println(result);
        
        
    }
}