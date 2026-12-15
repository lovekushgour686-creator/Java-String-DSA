/*Reverse a String

Problem:
Given a string, reverse it without using built-in reverse methods.

Example:
Input: "hello"
Output: "olleh" */

import java.util.Scanner;

public class String01 {
    public static void main(String[] args) {

        Scanner cin = new Scanner(System.in);
        System.out.print("Enter Sting ---> ");
        String name = cin.next();
        name = new String(name);
        String r = "";
        for (int i = name.length() - 1; i >= 0; i--) {
            r += name.charAt(i);

        }

        System.out.print("String Reverse :: ");
        System.out.println(r);
        cin.close();
    }
}