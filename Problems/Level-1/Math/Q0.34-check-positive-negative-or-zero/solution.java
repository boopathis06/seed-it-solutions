/**
 * Problem: Q0.34 - Check Positive, Negative, or Zero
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
      System.out.print((n<0)?"Negative":(n>0)?"Positive":"Zero");
    }
}
