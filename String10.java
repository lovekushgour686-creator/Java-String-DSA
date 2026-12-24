
/*Find Duplicate Characters */
import java.util.Scanner;

public class String10 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.print("Write text :: ");
        String s = cin.nextLine().trim();
        String r = s.replace(" ", "");
        for (int i = 0; i < r.length() - 1; i++) {
            int count = 1;
            for (int j = i + 1; j < r.length(); j++) {
                if (r.charAt(i) == r.charAt(j)) {
                    count++;
                }
            }
            if (count > 1) {
                System.out.println(r.charAt(i) + "-->" + count);
            }
        }
        cin.close();
    }
}
