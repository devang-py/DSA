package dp.part2;

public class unboundKs {

    void print(int[][] dp){
        StringBuilder sb = new StringBuilder();

        for(int i=0 ;i<dp.length; i++){
            for(int j=0 ;j<dp[0].length; j++){
                sb.append(dp[i][j]+" ");
            }
            sb.append('\n');
        }

        System.out.println(sb);
    }

    int unboundedKnapsack(int val[], int wt[], int W){
        int n =val.length;
        int dp[][] = new int[n+1][W+1];

        for(int i=0; i<W+1; i++)         //initalize
            dp[0][i]= 0;
        for(int i=0 ;i<n+1; i++)
            dp[i][0] =0;

        for(int i=1; i<n+1; i++) {
            for(int j=1; j<W+1; j++){
                if(wt[i-1] <= j){
                    dp[i][j] = Math.max(val[i-1]+dp[i][j-wt[i-1]] , dp[i-1][j]);
                }else{
                    dp[i][j]= dp[i-1][j];
                }
            }
        }

        print(dp);
        return dp[n][W];
    }
    
    void main(){
        int val[]= {15,14,10,45,30};
        int wt[]= {2,5,1,3,4};
        int W= 7;

        System.out.println("the max profit is: "+ unboundedKnapsack(val, wt, W));
    }
}
