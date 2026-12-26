import java.util.Scanner;

/*You are given a string s, containing only lowercase letters. Count the number of vowels and the number of consonants.

If vowel count > consonant return 1.
If vowel count < consonant return -1.
If vowel count = consonant return 0. */
public class String12 {

    public static void main(String[] args) {

        Scanner cin = new Scanner(System.in);
        int vowel = 0;
        int consonant = 0;
        System.out.println("Write content in String :: ");
        String str = cin.next();

        System.out.println("Count the number of vowels and consonants :: -----------> ");
        for (int i = 0; i < str.length(); i++) {
            char x = str.toLowerCase().charAt(i);
            if (x == 'i' || x == 'o' || x == 'u' || x == 'a' || x == 'e') {
                vowel++;
            } else {
                consonant++;
            }
        }

        if (vowel > consonant) {
            System.out.println(" Vowel :: 1");
        } else if (vowel < consonant) {
            System.out.println(" consonant :: -1");
        } else {
            System.out.println(" Vowel == consonant :: 0");
        }
        cin.close();
    }
}
