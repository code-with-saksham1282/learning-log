package Pattern_Printing;

import java.util.Scanner;

public class P4 {
    static void print4(int n){
        for (int i = 1; i <n ; i++) {
            // Left side
            for(int j = 1;j<=i;j++){
                System.out.print(j);
            }
            // Spaces
            for(int j = 1;j<=2*(n-i);j++){
                System.out.print(" ");
            }
            // Right side
            for (int j = i; j>=1 ; j--) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        print4(n);
    }
}
