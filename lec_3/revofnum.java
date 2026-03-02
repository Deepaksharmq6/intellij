package lec_3;

import java.util.Scanner;

public class revofnum {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int temp = 0;
        while(n !=0){
            temp*= 10;
            temp += (n%10);
            n/=10;



        }



        System.out.println(temp);


    }
}
