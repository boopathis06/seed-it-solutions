/**
 * Problem: Q0.52 - Print Numbers from 1 to N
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
      int num=sc.nextInt();
      for(int i=1;i<=num;i++)
      {
          System.out.print(i+" ");
      }
    }
}
