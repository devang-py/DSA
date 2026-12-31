package sets;
import java.util.*;
public class hset {
    public static void main(String[] args) {
        HashSet<Integer> set =  new HashSet<>();

        set.add(1);
        set.add(4);
        set.add(15);
        set.add(5);
        set.add(44);
        set.add(51);

        Iterator it = set.iterator();
        while(it.hasNext()){
            System.out.print(it.next()+ " ");
        }
    }

}
