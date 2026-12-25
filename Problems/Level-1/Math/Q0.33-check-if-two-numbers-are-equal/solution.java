/**
 * Problem: Q0.33 - Check if Two Numbers are Equal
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
      int num1=sc.nextInt();
      int num2=sc.nextInt();
      System.out.print((num1==num2)?"Equal":"Not Equal");
    }
}
