package dp.part5;

public class mountainRange {

    int tabulation(int n) {
        int dp[] =new int[n+1] ;

        dp[0] =1;
        dp[1] =1;

        for(int m=2; m<n+1; m++ ){
            for(int j=0; j<m ;j++) {
                int inside =dp[j];
                int outside =dp[m-j];
                dp[m] += inside * outside;
            }
        }

        return dp[n];
    }
    
    void main() {
        int n =5;
        //find how many mountains can be formed using
        //5 pairs of upstroke and downstroke
        System.out.println(tabulation(n));;
    }
}
