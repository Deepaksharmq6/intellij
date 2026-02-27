package lec_2;

import java.util.Scanner;

public class even_or_odd {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no");

        int n = sc.nextInt();
        if (n%2==0){
            System.out.println("even");}
        else System.out.println("odd");
    }


}
