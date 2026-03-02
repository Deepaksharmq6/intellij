package lec_3;

import java.util.Scanner;

public class HW {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter n ");
        int n = sc.nextInt();
        int a = 1;
        for (int i = 0; i < n; i++) {
            System.out.println(a);
            a++;
            System.out.println(n-i);

        }
    }
}
