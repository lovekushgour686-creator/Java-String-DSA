/*Given two strings s1 and s2, remove every character from s1 that is present in s2. Return the resulting string. Both strings contain only lowercase English letters, and |s1| > |s2|.

Examples:

Input: s1 = "computer", s2 = "cat"
Output: "ompuer"
Explanation: After removing characters(c, a, t) from string1 we get "ompuer".
Input: s1 = "occurrence", s2  = "car"
Output: "ouene"
Explanation: After removing characters (c, a, r) from string1 we get "ouene".*/

import java.util.*;
import java.util.Scanner;

public class String16 {
    public static void main(String[] args) {

        Scanner cin = new Scanner(System.in);
        System.out.println("Write content in String first :: ");
        String s1 = cin.next();
        System.out.println("Write content in String second :: ");
        String s2 = cin.next();

        StringBuilder SB = new StringBuilder();
        LinkedHashMap<Character, Integer> sb = new LinkedHashMap<>();
        System.out.println("Removing every charater from s1 that is present in s2 :: ");
        for (int i = 0; i < s2.length(); i++) {
            sb.put(s2.charAt(i), 0);

        }

        for (int i = 0; i < s1.length(); i++) {
            if (sb.containsKey(s1.charAt(i))) {
                sb.remove(s1.charAt(i));
            }
            else
            {
                SB.append(s1.charAt(i));
            }

        }
System.out.println(SB.toString());
        for (Map.Entry<Character, Integer> e : sb.entrySet()) {
            SB.append(e.getKey());
        }
        System.out.println(SB.toString());
    

    }
}
