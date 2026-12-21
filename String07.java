import java.util.Scanner;

public class String07 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.print("Write text :: ");
        String str = cin.nextLine();

        String result = str.replace(" ", "");

        System.out.println("After removing spaces: " + result);
        cin.close();
    }
}
