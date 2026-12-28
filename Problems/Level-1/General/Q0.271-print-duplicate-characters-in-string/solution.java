/**
 * Problem: Q0.271 - Print Duplicate Characters in String
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-28
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      String str=sc.nextLine().toLowerCase();
      int len =str.length();
      for(int i=0;i<len;i++){
        if(str.charAt(i)==' '){
          continue;
        }
        int count=0;
        Boolean check=false;
        for(int k=0;k<i;k++){
          if(str.charAt(k)==str.charAt(i)){
            check=true;
            break;
          }
        }
        if(check){
          continue;
        }
        for(int j=0;j<len;j++){
          if(str.charAt(i)==str.charAt(j))
            count++;
        }
        if(count>1){
          System.out.print(str.charAt(i)+" ");
        }
      }
    }
}
