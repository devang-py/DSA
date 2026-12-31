package dp.part2;
import java.util.*;
//implemented tabulation method 

public class targetSumSubSet {

    boolean tagrtSumTab(int arr[] , int sum){
        int n = arr.length;
        boolean dp[][] = new boolean [n+1][sum+1];

        for(int i=0 ;i<n+1 ;i++)
            dp[i][0]= true;

        
    }
    
    void main(){
        int nums[] = {4,2,7,1,3};
        int target= 10;
        int n= nums.length;
        
        
    }
}
