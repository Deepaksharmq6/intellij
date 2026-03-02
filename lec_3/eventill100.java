package lec_3;

import java.util.Scanner;

public class eventill100 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 0; i <= n; i = i + 1) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

    }

}
