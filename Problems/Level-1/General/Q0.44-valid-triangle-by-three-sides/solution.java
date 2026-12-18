/**
 * Problem: Q0.44 - Valid Triangle by Three Sides
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-18
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int n1=sc.nextInt();
      int n2=sc.nextInt();
      int n3=sc.nextInt();
      if(n1<n2+n3&&n2<n1+n3&&n3<n1+n2){
        System.out.println("Valid");
      }
      else{
        System.out.println("Not Valid");
      }
    }
}
