/* Remove All Spaces from a String

Problem:
Remove all spaces from a string.

Example:
Input: "Java is fun"
Output: "Javaisfun" */

import java.util.Scanner;

public class String06 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.print("Write Teext ::");
        String s = cin.nextLine();

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != ' ') {
                System.out.print(s.charAt(i));
            }
        }
        cin.close();
    }
}
