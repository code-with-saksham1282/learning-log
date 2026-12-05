package Pattern_Printing;

import java.util.Scanner;

public class P20 {
    static void p20(int n) {
        // for upper half
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            for (int j = 1; j<=2*(n-i); j++) {
                System.out.print("  ");
            }
            for (int j = i; j>=1; j--) {
                System.out.print("* ");
            }

            System.out.println();
        }
        // for lower half
        for (int i = n-1; i>=1 ; i--) {
            for (int j = 1; j <=i ; j++) {
                System.out.print("* ");
            }
            for (int j = 1; j<=2*(n-i); j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <=i ; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        p20(n);
    }
}
