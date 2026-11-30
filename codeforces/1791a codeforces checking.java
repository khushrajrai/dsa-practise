// A. Codeforces Checking
// time limit per test 1 second
// memory limit per test 256 megabytes

// Given a lowercase Latin character (letter), check if it appears in the string "codeforces".
// Input
// The first line of the input contains an integer t (1 <= t <= 26) — the number of test cases.
//
// The only line of each test case contains a character c — a single lowercase Latin character (letter).
// Output
// For each test case, output "YES" (without quotes) if c satisfies the condition, and "NO" (without quotes) otherwise.
//
// You can output the answer in any case (for example, the strings "yEs", "yes", "Yes" and "YES" will be recognized as a positive answer).
// Example
// Input
// 10
// a
// b
// c
// d
// e
// f
// g
// h
// i
// j
// Output
// NO
// NO
// YES
// YES
// YES
// YES
// NO
// NO
// NO
// NO
import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        String target = "codeforces";
        while (t-- > 0) {
            String c = sc.next();
            if (target.contains(c)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
