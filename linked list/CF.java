import java.util.*;

public class CF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            solve(arr, n);
        }
        sc.close();
    }
    
    static void solve(int[] arr, int n) {
        ArrayList<Integer> mod2 = new ArrayList<>();
        ArrayList<Integer> mod3 = new ArrayList<>();
        ArrayList<Integer> mod6 = new ArrayList<>();
        ArrayList<Integer> others = new ArrayList<>();
        
        // Categorize numbers
        for (int num : arr) {
            if (num % 6 == 0) {
                mod6.add(num);
            } else if (num % 2 == 0) {
                mod2.add(num);
            } else if (num % 3 == 0) {
                mod3.add(num);
            } else {
                others.add(num);
            }
        }
        
        // Build the optimal arrangement
        ArrayList<Integer> result = new ArrayList<>();
        
        // Put all numbers divisible by 6 first
        result.addAll(mod6);
        // Then numbers divisible by 2
        result.addAll(mod2);
        // Then numbers divisible by 3
        result.addAll(mod3);
        // Then others
        result.addAll(others);
        
        // Print result
        for (int i = 0; i < n; i++) {
            System.out.print(result.get(i) + (i == n - 1 ? "\n" : " "));
        }
    }
}