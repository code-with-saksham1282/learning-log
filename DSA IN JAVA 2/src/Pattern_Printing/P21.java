package Pattern_Printing;

import java.util.Scanner;

public class P21 {
    static void p21(int n) {
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <=n; j++) {
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
       public static void main(){
        Scanner sc = new Scanner(System.in);
       int  n = sc.nextInt();
        p21(n);
    }
}
