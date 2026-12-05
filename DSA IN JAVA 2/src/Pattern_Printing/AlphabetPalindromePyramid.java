package Pattern_Printing;

import java.util.Scanner;

public class AlphabetPalindromePyramid {
    static void print01(int n){
        for(int i = 1; i<=n;i++){
            for(int j =1;j<n-i+1;j++ ){
                System.out.print("  ");
            }
            for(int j =1;j<i;j++ ){
                System.out.print((char)(j+64)+" ");
            }
            for(int j=i;j>=1;j--){
                System.out.print((char)(j+64)+" ");
            }
            System.out.println();
        }
    }
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        print01(n);

    }
}
