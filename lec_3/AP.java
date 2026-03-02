package lec_3;

import java.util.Scanner;

public class AP {
    private static Object i;

    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // changing i is confusing take extr variable instead

        for (int i = 2; i <=( 3*n-1 );i +=3) {
            System.out.println(i);
        }

    }
}
