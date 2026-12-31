import java.lang.reflect.Array;
import java.util.*;

public class AsDiffLogic {
    public static void main(String[] args) {
        int start[] ={1,3,0,5,8,5};
        int end[] = {2,4,6,7,9,9};//note that the ending array is sorted 

        int activities[][]= new int[start.length][3];

        //putting the values [0][0] = Idx , [0][1] =start , [0][2]= end
        for(int i=0 ; i<start.length ; i++){
            activities[i][0] = i;
            activities[i][1]= start[i];
            activities[i][2]=end[i];
        }

        //sorting activities on the basis of end array -> lambda function 
        Arrays.sort(activities , Comparator.comparingDouble(o -> o[2]));

        int maxAct=0;
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(activities[0][0]);

        //to track when the last meeting ended 
        maxAct=1;//we'll need to alwayss select the first activity according to our algo
        int lastEnd =activities[0][2];

        for(int i=1 ; i<end.length ; i++){
            if(activities[i][1] >= lastEnd){
                maxAct++;
                ans.add(activities[i][0]);
                lastEnd=activities[i][2];
            }
        }

        System.out.println("max activity : " + maxAct);
        //printing the activities 
        for(int i=0 ;i<ans.size() ;i++){
            System.out.print("A"+ans.get(i) +"  ");
        }
    }

}

