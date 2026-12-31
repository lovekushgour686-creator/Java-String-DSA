/*Given a string s and an integer k, count the number of distinct characters that appear in exactly k groups in the string.

A group is defined as one or more consecutive occurrences of the same character. For example, in the string "aaabbcca", the groups are "aaa", "bb", "cc" and "a".

Examples:

Input: s = "abc", k = 1
Output: 3
Explanation: The characters 'a', 'b' and 'c' each appear in exactly one group.
Input: s = "geeksforgeeks", k = 2
Output: 4
Explanation: The characters 'g', 'e', 'k' and 's' each appear in exactly two groups. */

import java.util.*;

public class String17 {

    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.println("Write content in String :: ");
        String str = cin.next().trim();
        HashMap<Character, Integer> map17 = new HashMap<>();
        System.out.println("Characher that appear exactly kth :: ");
        System.out.println("Enter  k-th :: ");
        int k = cin.nextInt();

        for (int i = 0; i < str.length(); i++) {
            if (i == 0 || str.charAt(i) != str.charAt(i - 1)) {
                if (map17.containsKey(str.charAt(i))) {
                    map17.put(str.charAt(i), map17.get(str.charAt(i)) + 1);
                } else {
                    map17.put(str.charAt(i), 1);
                }
            }
        }
        int count = 0;
        for (Map.Entry<Character, Integer> e : map17.entrySet()) {
            if (e.getValue() == k) {
                count++;
            }
        }
        System.out.println("Appears :: " + count);
        cin.close();
    }

}
