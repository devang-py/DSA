import java.util.*;

public class NGElement{


    public static void main(String[] args) {
        int arr[] = {6,8,0,1,3};
        
        Stack<Integer> s = new Stack<>();
        int[] nge = new int[arr.length];

        for(int i=nge.length-1 ; i>=0 ; i--){
            while(!s.isEmpty() && arr[s.peek()] <= arr[i] ){
                s.pop();
            }

            if(s.isEmpty()){
                nge[i] = -1;
            }else{
                nge[i] = arr[s.peek()];
            }

            s.push(i);
        }

        for(int i=0 ; i<nge.length ; i++){
            System.out.println(nge[i]);
        }
    }
}