/*Problem: Check if Two Strings are Anagrams

Two strings are anagrams if they contain the same characters with the same frequency, but possibly in a different order. */
import java.util.Arrays;
import java.util.Scanner;

public class String03 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.print("write first :: ");
        String name = cin.next();

        System.out.print("Write second :: ");
        String name1 = cin.next();

        char[] n1 = name.toLowerCase().toCharArray();
        char[] n2 = name1.toLowerCase().toCharArray();
        Arrays.sort(n1);
        Arrays.sort(n2);
        String F = new String(n1);
        String S = new String(n2);

        if (F.compareTo(S) == 0) {
            System.out.println("Aanagram");
        } else {
            System.out.println("Not Aanagram");
        }
        cin.close();
    }
}
