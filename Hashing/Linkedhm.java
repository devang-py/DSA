import java.util.*;

public class Linkedhm {
    public static void main(String[] args) {
        LinkedHashMap<String , Integer> lhm = new LinkedHashMap<>();

        //stores in order 1st pass = 1st printed 
        //uses doubly ll
        lhm.put("china" , 500);
        lhm.put("andaman", 10);
        lhm.put("berlin", 600);
        lhm.put("usa" , 900);

        //declaration syntax ---O(1)
        HashMap<String , Integer> hm = new HashMap<>();

        //put--- O(1)
        hm.put("china" , 500);
        hm.put("andaman", 10);
        hm.put("berlin", 600);
        hm.put("usa" , 900);


        System.out.println(lhm);
        System.out.println(hm);
    }
}
