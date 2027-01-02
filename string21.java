import java.util.*;

/*Given a string s consisting of lowercase English alphabets, spaces, tab characters (\t), 
and newline characters (\n), count the total number of words present in the string. 
A word is defined as a continuous sequence of lowercase English letters, while spaces, tabs, 
and newline characters act as separators between words.

Examples:

Input: s = "abc def"
Output: 2
Explanation: There is a space at 4th position which works as a seperator between "abc" and "def". */
public class string21 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        System.out.println("Enter content in String :: ");
        String str = cin.nextLine();

        if (str.trim().isEmpty()) {
            System.out.println("Words :: 0");
        } else {

            String[] arr = str.trim().split("\\s+");

            System.out.println("Split String into Words :: -------> ");

            System.out.println(arr.length);
        }

        cin.close();
    }
}
