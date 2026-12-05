package Recursion;

import java.util.Scanner;

public class FactorialofN {
    static int factorial(int n){
//        if(n==0) return 1;
//        if(n==1) return 1;
        if(n==0 || n==1) return 1;
        return n * factorial(n-1);
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.println(factorial(n));
        sc.close();
    }
}
