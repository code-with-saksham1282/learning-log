package TwodimensionalArrays;

import java.util.Scanner;


public class MultiplyMatrices {
    static void main() {
        Scanner sc = new Scanner(System.in);
       int r1= 2, c1 = 3;
       int r2 = 3, c2 = 2;
       int a[][] = {
               {5,6,7},
               {3,2,1}
       };
       int b[][] = {
               {10,11},
               {13,14},
               {15,12}
       };
       int c[][] = new int[r1][c2];
        for (int i = 0; i <r1 ; i++) {
            for (int j = 0; j <c2 ; j++) {
                for (int k = 0; k <c1 ; k++) {
                    c[i][j] += a[i][k]*b[k][j];
                }
            }
        }
        System.out.println("Resultant Matrix is");
        for (int i = 0; i <r1 ; i++) {
            for (int j = 0; j <c2 ; j++) {
                System.out.print(c[i][j]+" ");
            }
            System.out.println();
        }


    }
}
