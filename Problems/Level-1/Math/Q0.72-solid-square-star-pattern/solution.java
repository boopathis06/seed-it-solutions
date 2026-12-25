/**
 * Problem: Q0.72 - Solid Square Star Pattern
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
      for(int i=1;i<=n;i++){
        for(int j=1;j<=n;j++){
          System.out.print("*");
        }
        System.out.println();
      }
    }
}
