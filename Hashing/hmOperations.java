import java.util.*;

public class hmOperations{
    public static void main(String[] args) {
        //declaration syntax ---O(1)
        HashMap<String , Integer> hm = new HashMap<>();

        //put--- O(1)
        hm.put("china", 150);
        hm.put("india", 100);
        hm.put("usa", 200);

        //get -- O(1)
        int population = hm.get("usa");
        System.out.println(population);

        //if the key is not there it shoes "null"
        System.out.println( hm.get("hhh"));

        //containsKey -- O(1)
        boolean ans = hm.containsKey("india");
        System.out.println(ans);

        //remove-- O(1)
        System.out.println(hm); 
        hm.remove("china");
        System.out.println(hm);

        //size-- O(1)
        System.out.println(hm.size());

        //clear whole mappp
        hm.clear();
        //empty -- O(1)
        System.out.println(hm.isEmpty());

        //operations :-- get , put , size , containsKey , clear , isEmpty , remove all O(1)
    }
}