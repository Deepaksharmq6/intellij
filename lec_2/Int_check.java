package lec_2;

import java.util.Scanner;

public class Int_check {
    static void main() {
        Scanner sc = new Scanner(System.in);
        double n = sc.nextDouble();
        int x =(int)n;
        if (n-x>0){
            System.out.println("not");}
            else System.out.println("yes");


    }
}
