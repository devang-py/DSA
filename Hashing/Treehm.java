import java.util.*;

public class Treehm {
    public static void main(String[] args) {
        TreeMap<String , Integer> tm = new TreeMap<>();
//treemap -- internal imple : array and array[i] -- > cbt SELF BALANCING tree 
        //:RED BLACK TREES are used 
        //:KEYS ARE SORTED
        tm.put("china" , 500);
        tm.put("andaman", 10);
        tm.put("berlin", 600);
        tm.put("usa" , 900);

        //declaration syntax ---O(1)
        HashMap<String , Integer> hm = new HashMap<>();

        //put--- O(1)
        hm.put("china" , 500);
        hm.put("andaman", 10);
        hm.put("berlin", 600);
        hm.put("usa" , 900);


        System.out.println("TreeMap sorted keys in this one : " + tm);
        System.out.println("nomal hashmap : "+ hm);
    }
}
