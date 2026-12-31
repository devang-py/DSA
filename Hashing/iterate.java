import java.util.*;

public class iterate {
    public static void main(String[] args) {
        HashMap<String , Integer> hm = new HashMap<>();
        hm.put("china", 200);
        hm.put("nepal", 230);
        hm.put("usa", 500);
        hm.put("japan", 100);
        hm.put("dubai", 150);


        //we can also use entrySet()
        Set<String> set = hm.keySet();

        for(String k : set){
            System.out.println(k +"-> " + hm.get(k));
        }
    }
}
