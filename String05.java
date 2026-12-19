import java.util.Scanner;
/*Count Occurrences of a Character

Problem:
Find how many times a given character appears in a string.

Example:
Input: "banana", character 'a'
Output: 3 */

public class String05 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.print("Write Text :: ");
        String line = cin.nextLine();
        line = new String(line);
        System.out.print("Target ::  ");
        char target = cin.next().charAt(0);
        int t = 0;
        for (int i = 0; i < line.length(); i++) {
            if (line.charAt(i) == target) {
                t++;
            }
        }
        System.out.println("Occurrences :: " + t);
        cin.close();
    }
}
