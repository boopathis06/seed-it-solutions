/**
 * Problem: Q0.28 - Maximum of Three Numbers using Ternary
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-25
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int n=sc.nextInt();
      int m=sc.nextInt();
      int k=sc.nextInt();
      System.out.print((n<=m&&m>=k)?m:(n<=k&&k>=m)?k:n);
    }
}
