public class heapsortHW {
    //O(n * log(n))

    public static void heapsort(int[] arr ,int n){
        // step-1 --> tomake it max heap - call heapify from last lvl of nonleaf nodes  
        for(int i=n/2 ; i>=0 ; i--){
            heapify(arr, i,n);
        }

        //step-2  --> swap first and last
        //          1.heapify it (repair it and utrn it into maxheap)
        //          2.lock the last element till the array is sorted

        for(int i=n-1 ; i>0 ; i-- ){
            //sub step 1 -- 
            int temp = arr[0];
            arr[0]=arr[i];
            arr[i] = temp;

            //sub step 2 --
            heapify(arr ,0 ,i);
        }
    }

    public static void heapify( int[] arr ,int i , int size){
        //for descending we use minheap
        int left = 2*i+1;
        int right = 2*i+2;// i is par index just not to get confused hmph..
        int minIdx =i;
        //right side 
        if(right <size && arr[right] < arr[minIdx]){
            minIdx = right;
        }
        //left side 
        if(left < size && arr[left]< arr[minIdx]){
            minIdx = left;
        }
        //if anyother child is greater than parent than its index is changed
        if(minIdx != i){
            int temp = arr[i];
            arr[i] =arr[minIdx];
            arr[minIdx] =temp;

            heapify(arr, minIdx, size);
        }
    }
    public static void main(String[] args) {
        int arr[] = {1,2,4,5,3};

        heapsort(arr, arr.length);

        for(int i=0 ; i<arr.length ;i++){
            System.out.print(arr[i] + " ");
        }
    }
}
