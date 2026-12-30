/**
 * Problem: Q0.192 - Check Adam Number
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-30
 * Language: java
 */

import java.util.*;

class Main {
     public static void main (String[] args) {
    Scanner sc = new Scanner(System.in);
    long n= sc.nextLong();
       long r = Long.parseLong(new StringBuilder(""+n).reverse().toString());


       String a = new StringBuilder(""+(n*n)).reverse().toString();
       String b = ""+(r*r) ;

    if(a.equals(b))
      System.out.println("Yes");
    else
      System.out.println("No");
  }
}
