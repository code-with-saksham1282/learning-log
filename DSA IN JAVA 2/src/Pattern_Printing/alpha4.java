package Pattern_Printing;

import java.util.Scanner;

public class alpha4 {
    static void Alpha4(int n) {
        for (int i = n; i>=1; i--) {
            for (int j = i; j<=n; j++) {
                System.out.print((char)(j+64)+" ");
            }
            System.out.println();
        }
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Alpha4(n);
    }
}
