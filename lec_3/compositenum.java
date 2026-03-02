package lec_3;

import java.util.Scanner;

public class compositenum {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int n = sc.nextInt();

        boolean flag = true; // true means prime
        for(int i = 2; i<=n-1;i++){
            if(n%i == 0){ // 'i' to 'n' ka ek factor nikla
                flag = false; // 1 means composite
                break;
            }
        }
        if(flag==false) System.out.println("Composite Number");
        if(flag==true) System.out.println("Prime Number");


    }
}
