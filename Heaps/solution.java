import java.util.Scanner;

public class solution {

    static String bobBestMove(String s) {
        int removeIdx = -1;

        int i = 0;
        while (i < s.length()) {
            if (s.charAt(i) == '1') {
                if (i == s.length() - 1 || s.charAt(i + 1) == '0') {
                    removeIdx = i;
                    break;
                }
            }
            i++;
        }

        if (removeIdx == -1) {
            int j = s.length() - 1;
            while (j >= 0) {
                if (s.charAt(j) == '1') {
                    removeIdx = j;
                    break;
                }
                j--;
            }
        }

        StringBuilder sb = new StringBuilder(s);
        sb.deleteCharAt(removeIdx);
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            String s = sc.next();
            String best = null;

            int i = 0;
            while (i < s.length()) {
                if (s.charAt(i) == '0') {
                    StringBuilder sb = new StringBuilder(s);
                    sb.deleteCharAt(i);
                    String afterBob = bobBestMove(sb.toString());

                    if (best == null || afterBob.compareTo(best) > 0) {
                        best = afterBob;
                    }
                }
                i++;
            }

            System.out.println(best);
        }

        sc.close();
    }
}