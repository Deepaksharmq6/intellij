package lec_2;

import java.util.Scanner;

public class divisibleby5or3 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n%5 ==0 || n%3 == 0) {
            System.out.println("divisibleby 5 or 3");
        }
        else{
            System.out.println("not");
        }






    }
}
