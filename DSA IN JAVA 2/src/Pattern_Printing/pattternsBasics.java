package Pattern_Printing;

import java.util.Scanner;

public class pattternsBasics {
    // M-1: By creating object. Since, we are calling non-static func from static method
//    void printfunc(int n){
//        for (int i = 0; i <n ; i++) {
//            for (int j = 0; j <n ; j++) {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//    }
//
//    static void main(String[] args) {
//
//
//        Scanner sc = new Scanner(System.in);
//        int n =sc.nextInt();
//        pattternsBasics obj = new pattternsBasics(); // creates object
//        obj.printfunc(n);
//
//    }
    // M-2: make the func static
   static void printfunc(int n){
        for (int i = 0; i <n ; i++) {
            for (int j = 0; j <n ; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
       printfunc(n);

    }
}
