/**
 * Problem: Q0.87 - Half Diamond Consecutive Number Pattern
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
        for(int j=1;j<=i;j++){
          System.out.print(j);
        }
        System.out.println();
      }
      for(int i=n-1;i>0;i--){
        for(int j=1;j<=i;j++){
          System.out.print(j);
        }
        System.out.println();
      }
    }
}
