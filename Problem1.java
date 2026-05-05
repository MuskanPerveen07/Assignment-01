import java.util.*;

public class Problem1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        int n = s.length();
        String doubled = s + s;

        Set<Character> set = new HashSet<>();
        int left = 0;
        int sum = 0;
        int maxSum = 0;

        for (int right = 0; right < doubled.length(); right++) {
            char ch = doubled.charAt(right);

            // If duplicate or window size > n, shrink window
            while (set.contains(ch) || (right - left + 1) > n) {
                char leftChar = doubled.charAt(left);
                set.remove(leftChar);
                sum -= (leftChar - 'a' + 1);
                left++;
            }

            // Add current char
            set.add(ch);
            sum += (ch - 'a' + 1);

            // Update max sum
            maxSum = Math.max(maxSum, sum);
        }

        System.out.println(maxSum);
    }
}