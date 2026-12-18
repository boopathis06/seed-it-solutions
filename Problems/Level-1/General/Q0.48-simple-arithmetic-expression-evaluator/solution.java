/**
 * Problem: Q0.48 - Simple Arithmetic Expression Evaluator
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
      char ch=sc.next().charAt(0);
      int n2=sc.nextInt();
      switch(ch){
        case '+':
          System.out.print(n1+n2);
          break;
        case '-':
          System.out.print(n1-n2);
          break;
        case '*':
          System.out.print(n1*n2);
          break;
        case '/':
          System.out.print(n1/n2);
      }
    }
}
