package lec_3;

import java.util.Scanner;

public class akipwrb {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int prwr = 1;
        for (int i = 0; i < b; i++) {
          prwr *= a;

        }
        System.out.println(prwr);
    }
}
