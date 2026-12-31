package dp.part5;

import java.util.Arrays;

public class catlan {
    int catlanRecursion(int n){
        if(n==0 || n==1) {
            return 1;
        }

        int ans =0;//Cn
        //formula : Cn= C0.Cn-1 + C1.Cn-2 + ... + Cn-1.C0
        for(int i=0; i<=n-1 ;i++){
            ans += catlanRecursion(i) * catlanRecursion(n-i-1);
        }

        return ans;
    }

    int catlanMemo(int cat[] , int n) {
        if(n==0 || n==1) {
            return 1;
        }

        //check if already calculated
        if(cat[n] != -1){
            return cat[n];
        }

        //then calculate
        int ans=0;
        for(int i=0; i<=n-1 ; i++){
            ans+= catlanMemo(cat, i) * catlanMemo(cat, n-i-1);
        }

        return cat[n] = ans;
    }
    
    int catlanTab (int n){
        int[] dp = new int[n+1];

        dp[0] =1;
        if(n >= 1) {
            dp[1] =1;
        }

        for(int m=2 ;m<n+1; m++) {
            for(int j=0 ; j<m ; j++) {
                dp[m] += dp[j] * dp[m-j-1];
            }
        }

        return dp[n];
    }
    
    void main() {
        int n= 4;
        int cat[] = new int[n+1];
        Arrays.fill(cat, -1);
        System.out.println(catlanMemo(cat, n));
    }
}
