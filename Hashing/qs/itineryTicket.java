package qs;
import java.util.*;
public class itineryTicket {
    public static void main(String[] args) {
        HashMap<String,String> map = new HashMap<>();
        map.put("chennai" , "bengluru");
        map.put("mumbai" , "delhi");
         map.put("goa" , "chennai");
         map.put("delhi" , "goa");

        HashMap<String ,String> map2 = new HashMap<>();
        for (String city : map.keySet()) {
            map2.put(map.get(city) , city);
        }

        String start="";
        for(String key : map.keySet()){
            if(map2.get(key) == null){
                start=key;
            }
        }

        System.out.print(start);
        for(int i=0;i<map.size();i++){
            System.out.print("-> " + map.get(start));
            start= map.get(start);
        }
    }

}
