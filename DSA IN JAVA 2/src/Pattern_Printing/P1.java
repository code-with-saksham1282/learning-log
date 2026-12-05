package Pattern_Printing;

import java.util.Scanner;

public class P1 {
    static void print1(int n){
        for(int i =1;i<=n;i++){
            for(int j =1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j =1;j<=2*i-1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = n-1; i>=1 ; i--) {
 //       for(int i =n;i>=1;i--){
            for(int j =1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j =1;j<=2*i-1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main (String[] args)
    {
        Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            print1(n);
        }

    }


