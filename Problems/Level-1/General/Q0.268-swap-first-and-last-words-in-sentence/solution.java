/**
 * Problem: Q0.268 - Swap First and Last Words in Sentence
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-24
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      String str=sc.nextLine();
      String word[]=str.split(" ");
      int len_word=word.length;
        String temp=word[0];
        word[0]=word[len_word-1];
        word[len_word-1]=temp;
      for(int i=0;i<len_word;i++){
        System.out.print(word[i]+" ");
      }
    }
}
