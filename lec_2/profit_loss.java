package lec_2;

import java.util.Scanner;

public class profit_loss {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter cp");
        double cp= sc.nextDouble();
        System.out.println("Enter sp");
        double sp = sc.nextDouble();
//        double profit= sp-cp;
//        double loss = cp-sp;
        if (sp>cp){
            System.out.println("profit % is "+((sp-cp)*100)/cp);
//            System.out.println(profit);
        } else if (sp==cp) {
            System.out.println("No loss No profit");

        } else {
            System.out.println("loss % is "+((cp-sp)*100)/cp);
//            System.out.println(loss);
        }
    }
}
