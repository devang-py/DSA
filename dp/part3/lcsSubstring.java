
package dp.part3;
public class lcsSubstring {
    int longestCommonSubstring(String s1, String s2){
        
        int n= s1.length();
        int m= s2.length();
        int ans =0; // to maximize the values of dp by tracking max value with this

        int dp[][] = new int[n+1][m+1];

        //intialize
        for(int i=0; i<n+1 ;i++){
            dp[i][0]= 0;
        }
        for(int j=0; j<m+1 ; j++){
            dp[0][j] =0;
        }

        //bottom up tabulutaion 
        for(int i=1; i<n+1; i++) {
            for(int j=1; j<m+1; j++){
                if(s1.charAt(i-1) == s2.charAt(j-1)){
                    dp[i][j] = dp[i-1][j-1] +1;
                    ans = Math.max(ans, dp[i][j]);
                }else{
                    //means char doesnt match
                    dp[i][j] =0; // reset 
                }
            }
        }

        // just to see the whole dp not necessary
        for(int i=0 ;i<n+1; i++) {
            for(int j=0; j<m+1 ; j++){
                IO.print(dp[i][j] + " ");
            }
            IO.println();
        }

        return ans;
    }
    void main(){
        //tc and sc time and space is  O(n*m);
        //answer should be 2 -> "AB"
        String s1= "ABCDE";
        String s2 ="ABGCE";

        IO.println();
        IO.print(longestCommonSubstring(s1, s2));
    }
}
