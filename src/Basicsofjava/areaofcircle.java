package Basicsofjava;

import java.util.Scanner;

public class areaofcircle {
    static void main() {
        // Area of circle = pi*r*r
//        int r = 9;
//        System.out.println( 3.141592 * r * r );
//        double r = 3.8 ;
//        double a = 3.141592 * r * r ;
//        System.out.println(a);
        // volume of a sphere = 4/3 * pi * r * r * r
        // total surface area of cuboid = 2(lb + bh + hl)
//        double  r = 7;
//        double v = 4/3.0 * Math.PI * r * r * r ;
//        System.out.println(v);
//
//        // tsa of cuboid = 2(lb + bh + lh)
//        int l = 21 , b = 33, h = 9 ;
//        int tsa = 2 * ( l*b + b*h + l*h );
//        System.out.println(tsa);


//        Scanner sc = new Scanner(System.in); // input lene ke liye
//        System.out.print("enter radius: ");
//        double r = sc.nextDouble();
//        System.out.print("area is: ");
//        double a = Math.PI * r * r ;
//        System.out.println(a);

        // square of a number
        Scanner Sc = new Scanner(System.in);
        System.out.print("enter number: ");
        int x = Sc.nextInt();
        System.out.print("square of a number is: ");
        int s = x * x ;
        System.out.println(s);


        // total surface area of cuboid
        Scanner sc = new Scanner (System.in);
        int l = sc.nextInt();
        System.out.println("enter length: " + l);
        int h = sc.nextInt();
        System.out.println("enter height: " + h);
        int b = sc.nextInt();
        System.out.println("enter breadth: " + b);
        int a = 2*(l * b + b * h + h * l);
        System.out.println("tsa of a cuboid is: " + a);


















    }
}
