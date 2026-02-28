package lec_2;

import java.util.Scanner;

public class elseifladder{
    public static void main() {
        Scanner sb = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int a=sb.nextInt();
        if(a%3==0 && a%5==0){
            System.out.println("Rebel Kid");
        } else if (a%3 == 0) {
            System.out.println("Banu");
        }else if(a%5 == 0) {
            System.out.println("Riva");
        }else{
                System.out.println("Isha");
            }
        }
}
