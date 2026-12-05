package Pattern_Printing;

import java.util.Scanner;

public class P2 {
    static void print2(int n){
        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=i ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = 1; i <n ; i++) {
            for (int j = 1; j<n-i+1 ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      print2(n);
    }
}
