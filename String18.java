/*Write a program to reverse a string using two pointers. */

import java.util.Scanner;

public class String18 {
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.println("Write Content in String :: ");
        String str = cin.next().trim();

        char[] arr = str.toCharArray();

        for (int i = 0; i < arr.length / 2; i++) {
            char temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }
        System.out.println("Reverse String Using Two pointer ::-------> ");
        System.out.println(arr);
        cin.close();
    }
}
