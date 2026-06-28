package if_else;

import java.util.Scanner;

public class Absolutevalue {
    static void main() {

//        Scanner Sc = new Scanner(System.in);
//        System.out.print("enter number: ");
//        int n = Sc.nextInt();
//        if (n>=0) System.out.println(n);
//        else System.out.println(-n);

         // aise hm else ke bina bhi likh skte ha
        Scanner Sv = new Scanner(System.in);
        System.out.print("enter number: ");
        int m = Sv.nextInt();
        if (m<0) m= -m;
        System.out.println(m);

    }
}
