import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int countOdd = 0;
            int evenSEven = 0; // even numbers whose (x/2) is even
            int evenSOdd = 0;  // even numbers whose (x/2) is odd

            for (int i = 0; i < n; i++) {
                long x = sc.nextLong();
                if (x % 2 != 0) {
                    countOdd++;
                } else {
                    long s = x / 2;
                    if (s % 2 == 0) {
                        evenSEven++;
                    } else {
                        evenSOdd++;
                    }
                }
            }

            int ans = Math.max(countOdd, Math.max(evenSEven, evenSOdd));
            System.out.println(ans);
        }
    }
}