package dp.part5;

import java.util.Arrays;

public class MCM {

    int mcm(int[] arr, int i, int j) {
        if(i==j) {
            return 0;
        }

        int ans= Integer.MAX_VALUE;

        for(int k=i; k<= j-1 ;k++){
            int cost1= mcm(arr, i, k);
            int cost2= mcm(arr, k+1, j);
            int cost3= arr[i-1] * arr[k] * arr[j];
            int finalCost= cost1+cost2+cost3;
            ans= Math.min(ans, finalCost);
        }

        return ans;  
    }
    
    int mcmMemo(int[][] dp , int[] arr , int i, int j) {

        if(i==j) return 0;

        if(dp[i][j] != -1) {
            return dp[i][j];
        }


        int ans = Integer.MAX_VALUE;
        for(int k=i; k<= j-1 ;k++) {
            int cost1= mcmMemo(dp, arr, i, k);
            int cost2= mcmMemo(dp, arr, k+1, j);
            int cost3= arr[i-1] * arr[k] * arr[j];

            int finalCost= cost1+ cost2+ cost3 ;

            ans = Math.min(ans , finalCost);

        }

        return dp[i][j] = ans;
    }
    
    
    void main(){
        int arr[] ={1,2,3,4,3};
        int n= arr.length;

        int dp[][]=  new int[n][n];
      
        for(int i=0; i<n ; i++) 
            Arrays.fill(dp[i], -1);

        System.out.print("with memo: "+ mcmMemo(dp,arr, 1, n-1)+ " with recursion: " + mcm(arr, 1, n-1));
    }
}
