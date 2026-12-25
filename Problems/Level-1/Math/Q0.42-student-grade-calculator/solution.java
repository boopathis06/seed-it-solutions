/**
 * Problem: Q0.42 - Student Grade Calculator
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
      int mark=sc.nextInt();
      if(mark>=0&&mark<=100){
        if(mark>=91)
          System.out.print("Grade A");
        else if(mark>=76&&mark<=90)
          System.out.print("Grade B");
        else if(mark>=61&&mark<=75)
          System.out.print("Grade C");
        else if(mark<=60)
          System.out.print("Grade D");
      }
      else
        System.out.print("Invalid");
    }
}
