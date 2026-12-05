package Pattern_Printing;

import java.util.Scanner;

public class Alpha3 {
    static void Alpha3(int n){
        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j<=i ; j++) {
                System.out.print((char)(i+64)+" ");
            }
            System.out.println();
        }
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Alpha3(n);
    }
}
