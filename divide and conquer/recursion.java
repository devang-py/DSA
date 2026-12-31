public class recursion{
// print in decreasing order-------------------------
    public static void printdec(int n){
        if(n == 0)
            return;
        System.out.print(n + " ");
        printdec(n-1);
    }
//print in increasing order --------------------------
    public static void printinc(int n){
        if(n == 1){
            System.out.print(n + " ");
            return;
        }
        printinc(n-1);
        System.out.print(n + " ");
    }
// print factorial -------------------------
    public static int fact(int n ){
        if(n == 0){
            return 1;
        }
        int fn = n* fact(n-1);
        return fn;
    }
//print sum -----------------------------------------
    public static int sum(int n ){
        if(n<0){
            return -1;
        }
        if(n==1){
            return 1;
        }
        int sn_1 = sum(n-1);
        int sn = n + sn_1;
        return sn;
    }
//print fibbonacci series -------------------------------------
    public static int fibb(int n ){
        if(n<0){
            return -1;
        }
        if(n ==0){
            return 0;
        }
        if(n==1){
            return 1;
        }

        int fibbS = fibb(n-1) + fibb(n-2);
        return fibbS;
    }
//check if array is sorted or not using recurion ---------------------
    public static boolean isSorted(int arr[] ,int i){
        if(i == arr.length-1){
            return true;
        }
        if(arr[i] > arr[i+1]){
            return false;
        }
        return isSorted(arr, i+1);
    }
//check the first occurance of the given target and return index-----------------------------
    public static int firstOccur(int arr[] ,int n, int i){
        if(arr[i] == n){
            return i;
        }
        if(i == arr.length-1){
            return -1;
        }
        return firstOccur( arr, n ,i+1);
    }
//same check last occr of target and return index-------------------
    public static int lastOccurance(int arr[] ,int n, int i){
        if(i == arr.length-1){
            return -1;
        }
        int isFound = lastOccurance(arr, n, i+1);
        
        if(isFound == -1 && arr[i] == n){
            return i;
        }

        return isFound;
    }
//cal power of given integer----------------------------------------------
    public static int power(int x, int n ){
        if(n == 0){
            return 1;
        }
        return x * power(x, n - 1);
    }
//cal power using n/2 -----------------------------------------------------
    public static int optimisedPower(int x, int n ){
        if(n == 0 ){
            return 1;
        }
        // int xn = optimisedPower(x, n/2);
        int xnsqr = optimisedPower(x, n/2)*optimisedPower(x, n/2) ;
        if(n%2 != 0){
            xnsqr = x *xnsqr; 
        }
        return xnsqr;
    }
//tiling leetcode problem -----------------------------------------
    public static int tilingProb(int n){// represents 2 x n
        //base case
        if(n==0 || n==1){
            return 1;
        }
        //vertical choice
        int fnm1 = tilingProb(n-1);
        //horizontal choice
        int fnm2 = tilingProb(n-2);
        int totways= fnm1 + fnm2 ; 
        return totways;
    }

    // public static StringBuilder removeDuplicate(String str){

    // }
//pairing leetcode problemmm-----------------------------------------
    public static int PairingProb(int n ){
        if(n==1 || n==2){
            return n;
        }
        //for singles
        int fnm1 = PairingProb(n-1);
        //for pairs
        int fnm2 = PairingProb(n-2);
        int pairs = (n-2) * fnm2;
        
        return fnm1 + pairs;
    }
//give binary sttrings --------------------------------------------------------------
    public static void binstring(int n , int lastplace , String str){
        if(n==0 ){
            System.out.println(str);
            return ;
        }
        //for 0
        binstring(n-1, 0, str+"0");
        if(lastplace == 0){
            binstring(n-1, 1, str+"1");
        }
    }
    public static void main(String[] args) {
        // printinc(10);
        // int res = fact(6);
        // int res = fibb(6);
        // System.out.println(res);
        // int arr[] = {1 ,2 ,3 , 4, 5 , 6 , 5 , 7};
        binstring(3, 0, "");

    }
}