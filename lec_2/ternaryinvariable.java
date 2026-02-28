package lec_2;

import java.util.Scanner;

public class ternaryinvariable {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter no :");
        int n = sc.nextInt();

        int num = (n>=0)? 100 :0 ;
        System.out.println(num);


    }
}
