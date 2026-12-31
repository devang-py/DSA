package dp.part1;

public class fibonacci {
    
    int fibMemoization(int n, int f[]){
        
        if(n==0 || n==1){   //base case
            return n;
        }

        if(f[n] != 0){
            return f[n];    //check if already calculated
        }

        //stores the calculate val by recur and pass to next stack
        return f[n] = fibMemoization(n-1, f) + fibMemoization(n-2, f); 
    }

    int fibTabulation(int n){
        int fib[] = new int[n+1];   //initalize table {step-1}
        
        fib[0]=0; fib[1]=1;     //setting up base case{ step-2 }

        for(int i=2; i<=n; i++){
            fib[i]= fib[i-1]+ fib[i-2];     // calculate till n  { step-3 }
        }

        return fib[n];
    }

    void main(){
        int f[]= new int[7];
        IO.println("fibonacci of 6 through memoization: " + fibMemoization(6 , f));
        IO.println("fibonacci of 6 through tabulation: " + fibTabulation(6));
    }
}
