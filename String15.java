import java.util.Scanner;

/*You are given a string s, containing only lowecase letters. Count the number of vowels and the number of consonants.

If vowel count > consonant count then print - “Yes”(without quotes).
If vowel count < consonant count then print - “No”(without quotes).
If vowel count = consonant count then print - “Same”(without quotes).
Examples:

Input: s = thequickbrownfoxjumpsoverthelazydog
Output: No
Input: s = aaaaaa
Output: Yes
Input: s = abab
Output: Same */
public class String15 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        System.out.println("Enter String :::--- > ");
        String str = cin.nextLine().trim().toLowerCase();
        int v = 0;
        int c = 0;
        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) == 'a' || str.charAt(i) == 'i' || str.charAt(i) == 'o' || str.charAt(i) == 'u'
                    || str.charAt(i) == 'e') {
                v++;
            } else
                c++;

        }
        if (v > c) {
            System.out.println("YES");
        } else if (v < c) {
            System.out.println("NO");
        } else {
            System.out.println("SAME");
        }
        cin.close();
    }
}
