/**
 * Problem: Q0.32 - Odd or Even Parity Check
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
      System.out.print((n%2==0)?"Even":"Odd");
    }
}
