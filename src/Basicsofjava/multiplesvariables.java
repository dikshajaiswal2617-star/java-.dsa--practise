package Basicsofjava;

public class multiplesvariables {
    static void main() {
    int x=2,y=4,z=6;
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
        System.out.println(x+100);
        z=4;
        System.out.println(z);
        z=x;
        System.out.println(z);
        z=x+y;
        System.out.println(z);
        z=x*y;
        System.out.println(z);
        z=y/x;
        System.out.println(z);
        x=5;
        System.out.println("the value of x is:");
        System.out.println(x);
        System.out.print("the value of x is: ");
        System.out.println(x);
          y =2;
        System.out.print("the value of y is:");
        System.out.println(y);
        System.out.println("the value of y is:");
        System.out.println(y);
        // single line ma code likhna ha toh + krke inverted comma ke baad uss variable ko likh do
        System.out.println("the value of x is: "+ x);
        System.out.println("the value of y is: "+ y);
        System.out.println("the value of z is: "+ z);
        // strings ke baad wla variables bhi text ki tarah read hota ha
        System.out.println(""+x+y+z);
        System.out.println("the value of x+y+z:"+ x+y+z);
        System.out.println(x+y+z);
        System.out.println(x+y+""+z);
        System.out.println(x+""+y+z);


        int mussu = 100 ;
        int diksha = 99 ;
        System.out.println(mussu + diksha);
        /* _ or $ only these 2 special character can be used in variablenaming and
        naming number se start nh ho skti but can be in between and alphabet number and these 2 special character
         can be used for naming or space bhi nh rakh skte or int double class public void yeh sab bhi nh use kr skte

         */



    }
}
