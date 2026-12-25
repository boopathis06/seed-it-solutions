/**
 * Problem: Q0.65 - Print Lowercase Alphabet N Times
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
      while(num>0){
        for(char i='a';i<='z';i++){
          System.out.print(i+" ");
        }
        System.out.println();
          num--;
      }
    }
}
