package qs;
import java.util.*;

public class anagram {

    public static boolean ValidAnagram(String s1 , String s2){
        if(s1.length() != s2.length()) return false;

        HashMap<Character , Integer> hm = new HashMap<>();
        // step -1 take frequency of all char 
        for(int i=0 ; i<s1.length() ;i++){
            char ch =s1.charAt(i);
            hm.put(ch , hm.getOrDefault(ch, 0)+1);
        }

        //step-2 check -- if char get-- give nul ret false else at the end check isEmpty
        for(int i=0; i<s1.length(); i++){
            char ch= s2.charAt(i);
            if(hm.get(ch) == null) return false;
            hm.put(ch,hm.getOrDefault(ch, 0)-1 );
            if(hm.get(ch) ==0) hm.remove(ch);
        }

        return hm.isEmpty() ? true : false;
    }

    public static void main(String[] args) {
        String s1 = "race";
        String s2 ="cate";

        System.out.println(ValidAnagram(s1,s2));
    }
}
