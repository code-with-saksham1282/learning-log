package Pattern_Printing;

import java.util.Scanner;

public class P13 {
    static void p13(int n) {
        int i, j,num = 1;
        for ( i = 1; i <= n; i++) {
            for (j = 1; j <= i; j++) {
                System.out.print((num++)+" ");
            }
            System.out.println();

        }
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        p13(n);
    }
}
