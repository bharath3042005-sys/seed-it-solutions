/**
 * Problem: Q0.269 - Most Frequent Character in String
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-28
 * Language: java
 */

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

      HashMap<Character,Integer> map = new LinkedHashMap<>();

      for(char ch : s.toCharArray()) {
        if (ch!=' ') {
          map.put(ch,map.getOrDefault(ch,0)+1);
        }
      }
      char maxChar =' ';
      int maxCount = 0;

      for(char ch : map.keySet()) {
        if(map.get(ch) > maxCount){
          maxCount = map.get(ch);
          maxChar = ch;
        }
      }
      System.out.println(maxChar+":"+maxCount);
    }
}
