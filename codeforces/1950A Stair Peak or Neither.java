// A. Stair, Peak, or Neither?
// time limit per test 1 second
// memory limit per test 256 megabytes

// You are given three digits a, b, and c. Determine whether they form a stair, a peak, or neither.
// - A stair satisfies the condition a < b < c.
// - A peak satisfies the condition a < b > c.

// Input
// The first line contains a single integer t (1 <= t <= 1000) — the number of test cases.
//
// The only line of each test case contains three digits a, b, c (0 <= a, b, c <= 9).

// Output
// For each test case, output "STAIR" if the digits form a stair, "PEAK" if the digits form a peak, and "NONE" otherwise (output the strings without quotes).

// Example
// Input
// 7
// 1 2 3
// 3 2 1
// 1 5 3
// 3 4 1
// 0 0 0
// 4 1 7
// 4 5 7
// Output
// STAIR
// NONE
// PEAK
// PEAK
// NONE
// NONE
// STAIR

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            if (a < b && b < c) {
                System.out.println("STAIR");
            } else if (a < b && b > c) {
                System.out.println("PEAK");
            } else{
                System.out.println("NONE");
            }
        }
    }
}