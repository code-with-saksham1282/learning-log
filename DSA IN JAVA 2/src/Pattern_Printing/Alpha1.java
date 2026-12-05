package Pattern_Printing;

import java.util.Scanner;

public class Alpha1 {
    static void alpha1(int n){
        for (int i = 0; i <n ; i++) {
            for (int j = 0; j <=i ; j++) {
                System.out.print((char)(j+65)+" ");
            }
            System.out.println();
        }
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        alpha1(n);
    }
}
