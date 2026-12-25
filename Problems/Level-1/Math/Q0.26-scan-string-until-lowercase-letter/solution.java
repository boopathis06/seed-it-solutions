/**
 * Problem: Q0.26 - Scan String Until Lowercase Letter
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
      String str=sc.nextLine();
      int len=str.length();
      for(int i=0;i<len;i++){
        if(str.charAt(i)>='a'&&str.charAt(i)<='z'){
          break;
        }
        System.out.print(str.charAt(i));
      }
    }
}
