/**
 * Problem: Q0.180 - Reverse an Integer
 * Category: General
 * Difficulty: Easy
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
      //int rev=0;
      while(n>0){
        int digit=n%10;
        System.out.print(digit);
        n/=10;
      }
    }
}
