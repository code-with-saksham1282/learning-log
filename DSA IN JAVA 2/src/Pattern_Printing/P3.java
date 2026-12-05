package Pattern_Printing;

import java.util.Scanner;

// BINARY RIGHT ANGLED TRIANGLE
public class P3 {
    static void print3(int n){
        for (int i = 0; i <n ; i++) {
            for(int j=0;j<=i;j++){
                if((i+j)%2==0){
                    System.out.print("1 ");
                }
                else{
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        print3(n);
    }
}
