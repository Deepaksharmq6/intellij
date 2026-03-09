package lec_5;

import java.util.Scanner;

public class permuandcomb {
    static int fact(int x) {
        int f = 1;
        for (int i = 1; i <= x ; i++) {
            f*= i;

        }
        return f;

    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();

        int ncr = (fact(n))/((fact(r)*fact(n-r)));
        int npr = fact(n)/(n-r);
        System.out.println(ncr);
        System.out.println(npr);

    }
}
