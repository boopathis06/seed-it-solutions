/**
 * Problem: Q0.278 - Reverse Odd Length Words in Sentence
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-29
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      String str=sc.nextLine();
      String word[]=str.split(" ");
      StringBuilder ans=new StringBuilder();
      for(int i=0;i<word.length;i++){
        if(word[i].length()%2!=0){
          ans.append(new StringBuilder(word[i]).reverse());
        }
        else{
          ans.append(word[i]);
        }
        if(i<word.length-1)
          ans.append(" ");
      }
      System.out.print(ans.toString());
    }
}
