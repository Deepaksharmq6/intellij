package lec_4;

import java.util.Scanner;

public class p3 {
    static void main(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1 ; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print((char)(j+96)+" ");

            }
            System.out.println();
        }
    }
}
