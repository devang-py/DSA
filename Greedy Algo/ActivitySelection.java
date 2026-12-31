import java.util.*;

public class ActivitySelection{

    public static void main(String[] args) {
        int start[] ={ 1,3,0,5,8,5};
        int end[] = {2,4,6,7,9,9};//note that the ending array is sorted 

        int maxAct=1;
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(0);

        //to track when the last meeting ended  
        int lastEnd =end[0];
        for(int i=1 ; i<end.length ; i++){
            if(start[i] >= lastEnd){
                maxAct++;
                ans.add(i);
                lastEnd=end[i];
            }
        }

        System.out.println("max activity : " + maxAct);
        //printing the activities 
        for(int i=0 ;i<ans.size() ;i++){
            System.out.print("A"+ans.get(i) +"  ");
        }
    }
}