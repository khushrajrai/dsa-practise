// A. Two Vessels
// time limit per test 1 second
// memory limit per test 256 megabytes

// You have two vessels with water. The first vessel contains a grams of water, and the second vessel contains b grams of water. Both vessels are very large and can hold any amount of water.
//
// You also have an empty cup that can hold up to c grams of water.
//
// In one move, you can scoop up to c grams of water from any vessel and pour it into the other vessel. Note that the mass of water poured in one move does not have to be an integer.
//
// What is the minimum number of moves required to make the masses of water in the two vessels equal? Note that you cannot perform any actions other than the described moves.
// Input
// Each test contains multiple test cases. The first line contains the number of test cases t (1 <= t <= 1000). The description of the test cases follows.
//
// Each test case consists of a single line containing three integers a, b, and c (1 <= a, b, c <= 100) — the mass of water in the first vessel, the mass of water in the second vessel, and the capacity of the cup, respectively.
// Output
// For each test case, output a single integer — the minimum number of moves required to make the masses of water in the two vessels equal.
// Example
// Input
// 6
// 3 7 2
// 17 4 3
// 17 17 1
// 17 21 100
// 1 100 1
// 97 4 3
// Output
// 1
// 3
// 0
// 1
// 50
// 16
// Note
// In the first test case, there are 3 grams of water in the first vessel and 7 grams in the second vessel. The capacity of the cup is 2 grams. You can scoop 2 grams of water from the second vessel and pour it into the first vessel. Then both vessels will contain 5 grams of water. Total moves: 1.
// In the second test case, you can pour 3 grams from the first vessel into the second twice, and then 0.5 grams once, making both vessels hold 10.5 grams. Total moves: 3.
import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int c = sc.nextInt();
            int diff = Math.abs(a - b);
            int step = 2 * c;
            System.out.println((diff + step - 1) / step);
        }
    }
}
