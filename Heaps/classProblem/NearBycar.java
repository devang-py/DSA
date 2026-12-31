package classProblem;
import java.util.*;

public class NearBycar {
    public static int getDis( int[] points ){
        int x = points[0] ;
        int y = points[1];
        int res = x*x + y*y;
        return (int)Math.sqrt(res);
    }

    public static void main(String[] args) {
        int[][] cors = {{3 , 3} , {5,-1} , {-2 , 4}};

        // sol^n
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int i=0 ; i<cors.length ; i++){
            int res = getDis( cors[i]);
            pq.add(res);
        }

        System.out.println(pq);
    }
}
