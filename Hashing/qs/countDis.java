package qs;
import java.util.*;
public class countDis {
    public static int Distinct(int[] arr){
        HashSet<Integer> set = new HashSet<>();

        for(int ele : arr){
            set.add(ele);
        }
        return set.size();
    }
    public static void main(String[] args) {
        int arr[] ={1,4,4,3,4,3,7,8,7,5};

        System.out.println(Distinct(arr));
    }
}
