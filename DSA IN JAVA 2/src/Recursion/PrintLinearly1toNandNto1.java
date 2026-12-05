package Recursion;

import java.util.Scanner;

public class PrintLinearly1toNandNto1 {
    // 1 TO N
//    static  void linearprint(int i,int n){
//        System.out.print(i+" ");
//        if(i==n) return;
//        linearprint(i+1,n);
//    }
//
//    static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        linearprint(1,n);
//    }
    // N TO 1
static  void linearprint(int i,int n){
//    System.out.print(i+" ");
    if(i<1) return;
    System.out.print(i+" ");
    linearprint(i-1,n);
}

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        linearprint(n,n);
    }
}
