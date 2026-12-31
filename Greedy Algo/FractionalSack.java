import java.util.*;

public class FractionalSack {
    
    public static void main(String[] args) {
        int val[] = {60,100,120};
        int weigth[] ={10,20,30};
        int W=50;
        
        double ratio[][]= new double[val.length][2];
        //0th column for the idx :: 1th column for the ratios

        for(int i=0 ; i<val.length ;i++){
            ratio[i][0] =i;
            ratio[i][1] = val[i]/(double)weigth[i];
        }

        Arrays.sort(ratio , Comparator.comparingDouble(o -> o[1]));

        int capacity =W;
        int finalAns=0;
        for(int i=ratio.length-1 ; i>=0 ; i--){
            int Idx = (int)ratio[i][0];
            if (capacity >= weigth[Idx]) {
                finalAns += val[Idx];
                capacity -= weigth[Idx];
            }else{
                finalAns += (ratio[i][1]*capacity); 
                break;
            }
        }

        System.out.println("final value = " + finalAns);
    }
}



