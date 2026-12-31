public class recurQ {

    static String digits[] = {"zero","one","two","three","four","five","six","seven","eight","nine"};
    public static void allOccur(int arr[] ,int key , int i){
        if(i == arr.length){
            return;
        }
        if(arr[i] == key){
            System.out.print(i + "  ");
        }
        allOccur(arr , key, i+1);
    }

    public static void numToString(int num  ){
        if(num ==0 ){
            return;
        }
        int lasdigit =num%10;
        numToString(num/10);
        System.out.print(digits[lasdigit] + " ");

    }

    public static void stingLen(String str , int i , int count ){ 
        if(i == str.length()){
            System.out.println(count);
            return;
        }
        count++;
        stingLen(str, i+1 , count);

    }
    public static void main(String[] args){
        int arr[ ] = {3, 2, 4, 5, 6, 2, 7, 2, 2},key = 2;
        stingLen("hello", 0, 0);
    }
}
