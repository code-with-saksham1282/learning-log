package Pattern_Printing;

import java.util.Scanner;

public class P5 {
    static void P5(int n){
        for (int i = n; i>=1 ; i--) {
//        for (int i = 1; i <=n ; i++) {
            for ( int j = i; j<=n; j++) {
                System.out.print(j+" ");
            }
            System.out.println();

        }
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        P5(n);
    }
}
