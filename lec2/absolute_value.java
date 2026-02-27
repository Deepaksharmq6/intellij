package lec2;

import java.util.Scanner;

public class absolute_value {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println();
        int n = sc.nextInt();
        if (n>=0){
            // n=-n here n>0 (BETTER)
            System.out.println(n);
        }
else
    System.out.println(-n);
    }
}
