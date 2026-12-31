package dp.part2;
public class kstabulation {

    int kstab(int[] val, int[] wt, int W){
        int n = val.length; // size of items 
        int dp[][]= new int[n+1][W+1];

        //initializing 
        for(int i=0;i<dp[0].length;i++){
            dp[0][i]=0;
        }
        for(int i=0 ;i<dp.length ;i++){
            dp[i][0] =0;
        }

        for(int i=1 ;i<n+1 ;i++){
            for(int j=1 ;j<W+1 ;j++){

                int v= val[i-1];
                int w= wt[i-1];

                if(w <=j){ // w of iteam is less then equal to allowed capacity  j-> is allowed capacity
                    int incProfit= v + dp[i-1][j-w];
                    int excProfit = dp[i-1][j];

                    dp[i][j] = Math.max(incProfit, excProfit);
                }

                else{
                    int excProfit = dp[i-1][j];
                    dp[i][j] =excProfit;
                }

            }
        }

        return dp[n][W];
    }

    void main(){
        int val[] ={15,14,10,45,30};
        int wt[] ={2,5,1,3,4};
        int W=7;

        System.out.println(kstab(val, wt, W));
    }
}
