/**
 * Problem: Q0.177 - Print First and Last Digits of a Number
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
      long n=sc.nextLong();
      if(n<10){
        System.out.print(n+" "+n);
      }
      else{
         long digit=0;
         long Last=n%10;
         while(n!=0){
           digit=n%10;
           n/=10;
         }
        long first=digit;
      System.out.print(first+" "+Last);
      }
    }
}
