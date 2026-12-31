package dp.part2;
public class ksMemoize {
    int ksRecur(int[] val, int[] wt, int W, int n, int[][] dp){

        if(n==0 || W==0){
            return 0;                               //base cases
        }
        
        if(dp[n][W] !=-1) return dp[n][W];          //if already recorded

        if(wt[n-1]<=W){
            int ans1= val[n-1] + ksRecur(val, wt, W-wt[n-1], n-1, dp);   //include 
            int ans2 = ksRecur(val, wt, W, n-1, dp);            //exclude

            dp[n][W] = Math.max(ans1, ans2);
            return dp[n][W];    
        }else{
            //exclude
            dp[n][W] = ksRecur(val, wt, W, n-1, dp);
            return dp[n][W];
        }
    }

    void main(){
        int val[] ={15,14,10,45,30};
        int wt[] ={2,5,1,3,4};
        int W=7;
        int[][] dp = new int[val.length+1][W+1];
        
        //init 
        for(int i=0 ; i<dp.length; i++){
            for(int j=0 ;i <dp[0].length; j++)
                dp[i][j]= -1;
        }

        System.out.println(ksRecur(val, wt, W, val.length, dp));
    }
}

