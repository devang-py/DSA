package dp.part3;

public class EditDist3 {

    //tc and sc = O(n*m)
    
    public static int EditDistance(String s1, String s2){
        int n = s1.length();
        int m = s2.length();

        int dp[][]= new int[n+1][m+1];

        //intialize 
        for(int i=0; i<n+1; i++) {
            for(int j=0 ;j<m+1; j++){
                if(i==0){
                    dp[i][j]= j;
                }
                if(j==0){
                    dp[i][j] = i;
                }
            }
        }

        //bottom up
        for(int i=1; i<n+1; i++){
            for(int j=1; j<m+1; j++){
                if(s1.charAt(i-1) == s2.charAt(j-1)){   //same 
                    dp[i][j] = dp[i-1][j-1];
                }else{  //diff
                    int add= dp[i][j-1] +1;     //add
                    int del= dp[i-1][j] +1;     //delete
                    int rep= dp[i-1][j-1] +1;     //replace 

                    dp[i][j] =Math.min(add, Math.min(del, rep));
                }
            }
        }

        return dp[n][m];
    }
    
    void main(){
        String word1= "intention";
        String word2= "execution";

        IO.print(EditDistance(word1, word2));
    }
}
