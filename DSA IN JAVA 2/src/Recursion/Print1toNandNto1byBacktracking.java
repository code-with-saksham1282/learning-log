package Recursion;

import java.util.Scanner;

public class Print1toNandNto1byBacktracking {
    // 1 to N by backtracking
//    static void print(int i,int n) {
//        if(i<1) return ;
//        print(i-1,n);
//        System.out.println(i);
//    }
//static void main(String[] args) {
//    Scanner sc = new Scanner(System.in);
//    int n = sc.nextInt();
//    print(n,n);
//}
//     N to 1 by backtracking
static void print(int i,int n) {
    if(i==n) return ;
    print(i+1,n);
    System.out.println(i);
}


    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        print(1,n);
    }
}
