/*Input Format

The first line contains a string denoting str .
The second line contains an integer denoting  k .
welcometojava
3
output-->
min-->ava
max--->wel
*/

import java.util.Scanner;

public class String08 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.print("Enter string :: ");
        String s = cin.next();

        System.out.print("Integer Denoting :: ");
        int k = cin.nextInt();

        String max = s.substring(0, k);
        String min = s.substring(0, k);

        for (int i = 0; i <= s.length() - k; i++) {
            String r1 = s.substring(i, k + i);

            if (r1.compareTo(max) > 0) {
                max = r1;
            }

            if (r1.compareTo(min) < 0) {
                min = r1;
            }

        }
        System.out.println("Lowest :: " + min + "\n Greater :: " + max);
        cin.close();
    }
}
