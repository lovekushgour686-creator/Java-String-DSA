// Check Patindrom String , if (yes) and else(no) ;

import java.util.Scanner;

public class String02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String A = sc.next();
        A = new String(A);

        String r = "";
        String org = A;
        for (int i = A.length() - 1; i >= 0; i--) {
            r = r + A.charAt(i);
        }
        A = org;

        if (A.equals(r)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
        sc.close();
    }
}
