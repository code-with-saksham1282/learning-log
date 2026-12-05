package Pattern_Printing;

import java.util.Scanner;

public class Alpha2 {
    static void alpha2(int n){
        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j<=n-i+1 ; j++) {
                System.out.print((char)(j+64)+" ");
            }
            System.out.println();
        }
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        alpha2(n);
    }
}
