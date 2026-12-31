package dp.part4;

public class wildCard {

    void print(boolean dp[][], int n, int m ){
        for(int i=0 ;i<n+1 ;i++) {
            for(int j=0 ; j<m+1; j++){
                System.out.print(dp[i][j]+ " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    boolean isMAtch(String s, String p){
        int n= s.length(); //vertical
        int m= p.length(); //horizontal

        boolean dp[][] = new boolean[n+1][m+1];

        //intialize---
        dp[0][0] =true;

        //s="..." & p=" "(empty)
        for(int i=1; i<n+1 ;i++){
            dp[i][0]= false;
        }

        //s=" "(empty) & p="..."
        for(int j=1; j<m+1 ; j++){
            if(p.charAt(j-1) == '*'){
                dp[0][j] = dp[0][j-1];      //false is default val in java
            }
        }

        //bottom up
        for(int i=1; i<n+1 ;i++){
            for(int j=1; j<m+1 ;j++){
                //c1-> iChar = jChar || jChar == ?                                           ---1
                if(s.charAt(i-1) == p.charAt(j-1) || p.charAt(j-1) == '?'){
                    dp[i][j] = dp[i-1][j-1];
                }

                //c2 -> for * can match with sequence or ignore(means empty)                ---2
                else if(p.charAt(j-1) == '*'){
                    dp[i][j] = dp[i-1][j] || dp[i][j-1];
                }

                else{//                                                                     ---3
                    dp[i][j] =false;                                                        
                }
            }
        }

        print(dp,n ,m);
        return dp[n][m];
    }
    
    void main(){
        String s= "baaabab";
        String p= "*****ba******ab";// ans-> true;

        String s1= "abcd";
        String p1= "a*?d";

        System.out.println(isMAtch(s1, p1));
    }
}
