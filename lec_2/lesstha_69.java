package lec_2;

import java.util.Scanner;

public class lesstha_69 {
    static void main() {
        Scanner sc = new Scanner(System.in );
        System.out.println("Enter no");
        double n = sc.nextDouble();
        if (n<69)
        {
            System.out.println("Yes less than 69");
        }
        else if (n  == 69){
            System.out.println("eqaul nos ");
        }
        else{
            System.out.println("Greater than 69");
        }
    }
}
