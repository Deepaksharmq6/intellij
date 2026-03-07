package lec_4;

import java.util.Scanner;

public class pattern_1 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("& ");

            }
            System.out.println();
        }
    }
}
