package dp.part2;
public class knapsack {
   

    int ksRecur(int[] val, int[] wt, int W, int n){
        //base cases
        if(n==0 || W==0){
            return 0;
        }
        

        if(wt[n-1]<=W){
            //include 
            int ans1= val[n-1] + ksRecur(val, wt, W-wt[n-1], n-1);
            //exclude
            int ans2 = ksRecur(val, wt, W, n-1);

            return Math.max(ans1, ans2);
        }else{
            //exclude
            return ksRecur(val, wt, W, n-1);
        }
    }

    void main(){
        int val[] ={15,14,10,45,30};
        int wt[] ={2,5,1,3,4};
        int W=7;

        
        System.out.println(ksRecur(val, wt, W, val.length));
    }
}
