/**
 * Problem: Q0.36 - Divisibility by 3 and 5 (Hi-Hello)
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
      if(n%3==0&&n%5==0)
        System.out.print("HiHello");
      else if(n%3==0)
        System.out.print("Hi");
      else if(n%5==0)
        System.out.print("Hello");
    }
}
