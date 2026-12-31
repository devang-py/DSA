import java.util.*;
import java.io.*;

public class cf {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            long x = sc.nextLong();
            long y = sc.nextLong(); 
            long k = sc.nextLong();

            sb.append(solve(x, y, k)).append("\n");
        }

        System.out.print(sb);
    }

    static long solve(long x, long y, long k) {
        // write your logic here
        long ans = 0;

        for(long i=0 ; i<k ;i++){
            long divisor = y + i;
          
                    ans += (x  + i) % divisor;
            
        }
        return ans;
    }
}