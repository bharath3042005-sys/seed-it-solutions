/**
 * Problem: Q0.212 - Count Zeros and Ones in Binary Array
 * Category: Arrays
 * Difficulty: Beginner
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-30
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n=sc.nextInt();
        int zero = 0, one = 0;

      for ( int i = 0;i<n;i++){
        int a = sc.nextInt();

        if(a == 0)
          zero++;
        else
          one++;
      }
      System.out.println("0:"+zero);
      System.out.println("1:"+one);
    }
}
