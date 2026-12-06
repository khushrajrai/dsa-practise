// A. Short Sort
// time limit per test 1 second
// memory limit per test 256 megabytes

// There are three cards with letters a, b, c placed in a row in some order. You can do the following operation at most once:
// - Pick two cards, and swap them.
//
// Is it possible that the row becomes abc after the operation? Output "YES" if it is possible, and "NO" otherwise.

// Input
// The first line contains a single integer t (1 <= t <= 6) — the number of test cases.
//
// The only line of each test case contains a single string consisting of each of the three characters a, b, and c once, representing the cards.

// Output
// For each test case, output "YES" if you can make the row abc with at most one operation, or "NO" otherwise.
//
// You can output the answer in any case (for example, the strings "yEs", "yes", "Yes" and "YES" will be recognized as a positive answer).

// Example
// Input
// 6
// abc
// acb
// bac
// bca
// cab
// cba
// Output
// YES
// YES
// YES
// NO
// NO
// YES

// Note
// In the first test case, we don't need to do any operations, since the row is already abc.
// In the second test case, we can swap c and b: acb -> abc.
// In the third test case, we can swap b and a: bac -> abc.
// In the fourth test case, it is impossible to make abc using at most one operation.

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            String s = sc.next();
            if (s.charAt(0) == 'a' || s.charAt(1) == 'b' || s.charAt(2) == 'c') {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}