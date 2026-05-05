import java.util.*;

public class Problem2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        // Step 1: Check if possible
        for (int i = 1; i < n; i++) {
            if ((arr[i] - arr[0]) % k != 0) {
                System.out.println(-1);
                return;
            }
        }

        // Step 2: Normalize array
        int[] temp = new int[n];
        for (int i = 0; i < n; i++) {
            temp[i] = (arr[i] - arr[0]) / k;
        }

        // Step 3: Sort
        Arrays.sort(temp);

        // Step 4: Choose median
        int median = temp[n / 2];

        // Step 5: Calculate operations
        int operations = 0;
        for (int i = 0; i < n; i++) {
            operations += Math.abs(temp[i] - median);
        }

        System.out.println(operations);
    }
}