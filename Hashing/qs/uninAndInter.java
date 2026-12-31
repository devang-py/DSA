package qs;
import java.util.*;
public class uninAndInter {
        public static void main(String[] args) {
        int arr1[] = {1,2,3,4,5};
        int arr2[]= {4,6,5,5,7};

        HashSet<Integer> set = new HashSet<>();

        for(int i=0;i<arr1.length; i++){
            set.add(arr1[i]);
        }
        for(int i=0;i<arr2.length; i++){
            set.add(arr2[i]);
        }

        System.out.println("uninon numbers are: " + set.size());
        //intersection now
        set.clear();
        int inter=0;
        for(int i=0 ;i<arr1.length ; i++){
            set.add(arr1[i]);
        }
        
        for(int i=0; i<arr2.length ;  i++){
            if(set.contains(arr2[i])){
                inter++;
                set.remove(arr2[i]);
            }
        }

        System.out.println("number of intersections are: " + inter);
    }
}
