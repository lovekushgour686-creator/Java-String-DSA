
/*4. Count letter in a String  */
import java.util.Scanner;

public class String09 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.print("Write text :: ");
        String s = cin.nextLine();
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ' ') {
                count++;

            }

        }
        System.out.println("Count words in String :: " + (s.length() - count));
        cin.close();
    }
}
