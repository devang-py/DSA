public class DCqans {
    
    public static void merge(String str[] , int si ,int mid , int ei){
        int i =si;
        int j =mid+1;
        int k=0;
        String[] temp = new String[ei-si+1];

        //main sort
        while(i<= mid && j <= ei){
            if(str[i].compareTo(str[j])<0){
                temp[k] = str[i];
                i++;
            }else{
                temp[k] = str[j];
                j++; // advance right pointer
            }
            k++;
        }
        //for lefft side leftover
        while(i <= mid){
            temp[k++] = str[i++];
        }
        //for right side leftover 
        while(j<= ei){
            temp[k++] = str[j++];
        }

        //copying elements from temp to main array
        for(i=si , k=0 ; k<temp.length ; i++,k++){
            str[i] = temp[k];
        }
    }


    public static void que1(String str[] , int si , int ei){
        if(si >= ei){
            return;
        }
        int mid = si + (ei-si)/2;
        //for left part 
        que1(str , si , mid);
        que1(str , mid+1 , ei);

        merge(str , si , mid , ei); 
    }

    public static boolean IsSorted(int arr[]){
        for(int i=0 ; i<arr.length-1 ; i++){
            if(arr[i] > arr[i+1]){
                return false;
            }
        }
        return true;
    }

    public static int CountInverssion(int arr[] ){
        boolean res = IsSorted(arr);
        int count=0 ;
        int i=0 ;
        if(res == true){
            return count;
        }

        while(i<arr.length-1){
            for( int j =i+1; j<=arr.length-1 ; j++ ){
                if(arr[i] > arr[j] ){
                    count++;
                }
            }
            i++;
        }
        return count;
    }

    public static void main(String[] args){
        // String[] arr = { "sun", "earth", "mars", "mercury"};
        // que1(arr , 0 , arr.length -1);
        int arr2[] =  {5,5,5};
        int result = CountInverssion(arr2);
        System.out.println(result);
        // for(int i =0 ; i< arr.length ; i++){
        //     System.out.print(arr[i] + " ");
        // }
    }
}