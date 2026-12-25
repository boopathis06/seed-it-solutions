/**
 * Problem: Q0.30 - Sort Four Integers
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
      int n=4;
      int a[]=new int[n];
      for(int i=0;i<n;i++){
        a[i]=sc.nextInt();
      }
      for(int i=0;i<n;i++){
        for(int j=i+1;j<n;j++){
          if(a[i]>a[j]){
            int temp=a[i];
            a[i]=a[j];
            a[j]=temp;
          }
        }
      }
      for(int i=0;i<n;i++){
        System.out.print(a[i]+" ");
      }
    }
}
