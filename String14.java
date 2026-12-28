
import java.util.Arrays;
import java.util.Scanner;

public class String14 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.println("Enter String (one) :: ");
        String str1 = cin.nextLine().toLowerCase();
        System.out.println("Enter string (second) :: ");
        String str2 = cin.nextLine().toLowerCase();
        boolean r;

        char c1[] = str1.toCharArray();
        char c2[] = str2.toCharArray();

        Arrays.sort(c1);
        Arrays.sort(c2);

        String f = new String(c1);
        String s = new String(c2);
        if (f.compareTo(s) == 0) {
            r = true;
        } else {
            r = false;
        }

        if (r) {
            System.out.println("Anagram");
        } else {
            System.out.println("Not Anagram");
        }
        cin.close();
    }
}
