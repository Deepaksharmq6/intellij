package lec_4;

import java.util.Scanner;

public class oddj_tri {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // int num = 1; for floyds
        for (int i = 1; i <= n; i++) {
            int num = 1;
            for (int j = 1; j <= i; j++) {
                System.out.print(2*num-1+" ");
                num++;

            }
            System.out.println();
        }





    }



}
