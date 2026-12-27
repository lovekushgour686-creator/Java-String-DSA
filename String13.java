import java.util.*;

/*GGiven a string s. Your task is to remove the vowels from the string.

Examples:

Input: s = "welcome to geeksforgeeks"
Output: "wlcm t gksfrgks"
Explanation: Vowels were ignored only consonents were returned in the same order.

Input: s = "what is your name ?"
Output: wht s yr nm ? */
public class String13 {
    public static void main(String[] args) {

        Scanner cin = new Scanner(System.in);
        System.out.println("Write content in String :: ");
        String s = cin.nextLine();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char x = s.toLowerCase().charAt(i);
            if (x != 'a' && x != 'e' && x != 'i' && x != 'o' && x != 'u' && x != 'A' && x != 'E' && x != 'I' && x != 'O'
                    && x != 'U') {

                sb.append(x);
            }
        }
        System.out.println(sb.toString());

        cin.close();
    }
}
