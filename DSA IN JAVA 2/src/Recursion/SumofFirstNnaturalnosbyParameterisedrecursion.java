package Recursion;

import java.util.Scanner;

public class SumofFirstNnaturalnosbyParameterisedrecursion {
    // Parameterised recursion
    static int printsum(int i,int sum) {
        if (i < 1) {
            System.out.println(sum);
            return sum;
        }
       return  printsum(i - 1, sum + i);
    }
//        static void printsum(int i, int sum){
//            if(i<1){
//                System.out.println(sum);
//                return;
//            }
//            printsum(i-1,sum+i);
//        }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printsum(n,0);
    }
}
