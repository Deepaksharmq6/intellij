package lec1;

import java.util.Scanner;

public class areaofcircle {
    static void main(String[] args) {
        //AREA of circle = pi*r*r
        Scanner sc = new Scanner(System.in);
        System.out.println("enter radius ");
        double r=sc.nextDouble();
        double area=3.14*r*r;
        System.out.println(area);

    }
}
