package dp.part1;
public class climbStairs {

    //normal 
    int csRecursion(int n){     //cs -> means climbStairs only
        if(n ==2 || n==1){  //base case -for 1 step 1 way -for 2 steps two way - (11, 2)
            return n;
        }

        return csRecursion(n-1)+ csRecursion(n-2);
    }

    //Climbing -- memoization 
    int csMemoisation(int n, int[] cs){
        if(n ==2 || n==1){  //base case -for 1 step 1 way -for 2 steps two way - (11, 2)
            return n;
        }

        if(cs[n] != 0){
            return cs[n];   //checks if that value is already calculated
        }

        return cs[n] =csMemoisation(n-1, cs) + csMemoisation(n-2, cs);
    }

    //Climbing -- tabulation - ith - is the value of ways to i
    int csTabualtion(int n){
        int[] cs = new int[n+1];

        //setting up base case
        cs[2]=2; cs[1]=1;

        for(int i=3 ;i<=n ;i++){
            cs[i] =cs[i-1]+ cs[i-2];
        }

        return cs[n];
    }

    void main(){
        int n=6;
        int[] cs = new int[n+1]; // for memoiz
    
        System.out.println("ways to climb are: "+ csMemoisation( n,cs));
        System.out.println("ways to climb are: "+ csTabualtion(n));
    }

}
