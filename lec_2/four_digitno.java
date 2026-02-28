package lec_2;

import java.util.Scanner;

public class four_digitno {
    public static void main() {
        Scanner sb = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = sb.nextInt();
        if (n > 999 && n < 10000) {
            System.out.println("4 Digit Number");
        } else {
            System.out.println("Not a 4 diit no ");
        }
        // for loop and count method is better


    }
}