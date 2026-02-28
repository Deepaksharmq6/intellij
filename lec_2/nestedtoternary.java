package lec_2;

import java.util.Scanner;

public class nestedtoternary {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no1");
        int a = sc.nextInt();
        System.out.println("enter no2");
        int b = sc.nextInt();
        System.out.println("enter no3");
        int  c = sc.nextInt();
        int num = (a>b)?((a>c)?a:c):((b>c)?b:c);
        System.out.println(num);



    }
}
