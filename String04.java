import java.util.Scanner;

/*Count Vowels in a String

Problem:
Count the number of vowels (a, e, i, o, u) in a string.

Example:
Input: "programming"
Output: 3 */
public class String04 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.print("Write Text to count vowels :: ");
        String V = cin.next();

        V = new String(V);
        int count = 0;
        for (int i = 0; i < V.length(); i++) {
            if (V.charAt(i) == 'a' || V.charAt(i) == 'A' || V.charAt(i) == 'e' || V.charAt(i) == 'E'
                    || V.charAt(i) == 'i' || V.charAt(i) == 'I' || V.charAt(i) == 'O' ||
                    V.charAt(i) == 'o' || V.charAt(i) == 'u' || V.charAt(i) == 'U') {
                count++;
            }
        }
        System.out.println("Vowels count :: " + count);
        cin.close();

    }
}
