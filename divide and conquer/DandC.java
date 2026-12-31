public class DandC{
    //means divide and conquer

//mergesort-------------------------------------------------------------------------------------------
    public static void merge(int arr[] , int si ,int mid  , int ei){
        int i = si;
        int j = mid+1;
        int k = 0;
        //making a temperory array
        int temp[] = new int[ei-si+1];

       //main sortm,'  ' 
        while(i<=mid && j<=ei){
            if(arr[i] < arr[j]){
                temp[k] = arr[i];
                i++;
            }else{
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        //for the leftover in left part
        while(i<=mid){
            temp[k++] = arr[i++];
        }

        //for the leftover in rigth part
        while(j<=ei){
            temp[k++] = arr[j++];
        }

        //overriding the elements of temp in main array
        for( k=0 , i=si ; k<temp.length ; k++,i++ ){
            arr[i] = temp[k];
        }
    }


    public static void mergesort(int arr[] , int si , int ei){
        //base case 
        if(si>= ei){
            return;
        }
        int mid = si + (ei - si)/2 ;
        //left part
        mergesort(arr, si, mid);
        //right part
        mergesort(arr, mid+1, ei);

        merge(arr, si, mid, ei);
    }
//-------------------------------------------------------------------------------------------------

    public static void QuickSort(int arr[] , int si , int  ei){
        //base casee
        if(si >= ei){
            return;
        }

        int pidx = partition(arr , si , ei);
        QuickSort(arr, si, pidx-1);//left part
        QuickSort(arr, pidx+1, ei);//right part
    }

    public static int partition(int arr[] , int si , int ei){
        int pivot = arr[ei];
        int i = si-1;

        for(int j=si ; j<ei ;j++ ){
            if(arr[j]<= pivot){
                i++;
                //swappingggggggggg hehe
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        //placing pivot from ei to its plaace after sortinggggg
        i++;
        int temp = pivot;
        arr[ei] = arr[i];
        arr[i] = temp  ;
        return i ;
    }

//---------------------------------------------------------------------------------------------------------
//this is algorithm for searching in an sorted rotated array
    public static int searchBinRotated(int arr[] ,int tar , int si, int ei ){
        if(si>ei){
            return -1;
        }

        //kaam 
        int mid = si + (ei-si)/2;
        //case found
        if(arr[mid] == tar){
            return mid;
        }
        //mid is on l1
        if(arr[si] <= arr[mid]){
            //case a: tar on left
            if(arr[si] <= tar && tar <= arr[mid]){
                return searchBinRotated(arr, tar, si, mid-1);
            }else{
                //case b: tar is on right
                return searchBinRotated(arr, tar, mid+1, ei);
            }
        }
        //mid is on L2 
        else{
            //case c: tar on left
            if(arr[mid]<=tar && tar<=arr[ei]){
                return searchBinRotated(arr, tar, mid+1, ei);
            }else{
                //cade D: tar on right 
                return searchBinRotated(arr, tar, si, mid-1);
            }
        }
    }
    public static void main(String[] args) {
        // int array[] = {6 ,3 , 9 ,5,2 ,8};
        int arr[] = {4,5,6,7,0,1,2};//output :4
        
        System.out.println(searchBinRotated(arr, 0, 0, arr.length-1));
        // for(int i=0 ; i<arr.length ; i++){
        //     System.out.print(arr[i] + " ");
        // }    
    }
}