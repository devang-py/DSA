package dp.part3;

public class rodcutting {

    void print(int[][] dp){
        for(int i=0 ;i <dp.length ;i++) {
            for(int j=0 ;j < dp[0].length ;j++){
                System.out.print(dp[i][j]+ " ");
            }
            System.out.println();
        }
    }

    int rodCutting(int[] length, int value[], int totrod){
        int n= length.length;

        int[][] dp = new int[n+1][totrod+1];

        //initialize
        for(int i=0; i<=n; i++){
            for(int j=0 ;j<=totrod ;j++){
                if(i==0 || j==0) dp[i][j] = 0;
                }
        }   


        for(int i=1; i<n+1; i++) {
            for (int j=1; j<totrod+1 ;j++ ){

                //case -1 include and exclude both
                if(length[i-1] <= j){
                    dp[i][j] = Math.max(value[i-1]+dp[i][j- length[i-1]] , dp[i-1][j]);
                }else{
                    //only exclude 
                    dp[i][j]= dp[i-1][j];
                }

            }
        }

        //print the dp 
        print(dp);

        return dp[n][totrod];
    }
    void main(){
        int length[] ={ 1,2,3,4,5,6,7,8 };
        int value[]= {1,5,8,9,10,17,17,20};
        int totrod=8;

        int ans= rodCutting(length, value, totrod);
        System.out.println("max value you can get is : " + ans);
    }
}
