/**
 * Problem: Q0.89 - Half Diamond Suffix Number Pattern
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
      for(int i=n;i>0;i--){
        for(int j=i;j<=n;j++){
          System.out.print(j);
        }
        System.out.println();
      }
      for(int i=2;i<=n;i++){
        for(int j=i;j<=n;j++){
          System.out.print(j);
        }
        System.out.println();
      }
    }
}
