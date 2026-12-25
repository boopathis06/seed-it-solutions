/**
 * Problem: Q0.24 - Maximum of Two Numbers using Ternary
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
      int n1=sc.nextInt();
      int n2=sc.nextInt();
      System.out.print((n1<=n2)?n2:n1);
    }
}
