package Recursion;

import java.util.Scanner;

public class PrintNameNtimesusingRecursion {
    static void printname(int i,int n){
       // System.out.println("Saksham");
       // if(i>=n) return;
        if(i>n) return;
        System.out.println("Saksham");
        printname(i+1,n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printname(1,n);
    }
}
