/* Count word By using 

-> trimming;
->s.isEmpty;
->Split;

*/

import java.util.Scanner;

public class String11 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.print("Enter :: ");
        String n = cin.nextLine().trim();

        if (n.isEmpty()) {
            System.out.println("Count :: 0");
        } else {
            String word[] = n.split("\\s+");
            System.out.println("Count :: " + word.length);
        }
        cin.close();
    }
}
