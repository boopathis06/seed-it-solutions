/**
 * Problem: Q0.39 - Day of Week from Number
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
      switch(num){
        case 0:
          System.out.print("Sunday");
          break;
        case 1:
          System.out.print("Monday");
          break;
        case 2:
          System.out.print("Tuesday");
          break;
        case 3:
          System.out.print("Wednesday");
          break;
        case 4:
          System.out.print("Thursday");
          break;
        case 5:
          System.out.print("Friday");
          break;
        case 6:
          System.out.print("Saturday");
          break;
        default:
          System.out.print("Invalid");
      }
    }
}
