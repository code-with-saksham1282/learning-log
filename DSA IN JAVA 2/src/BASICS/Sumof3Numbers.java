package BASICS;

import java.util.Scanner;

public class Sumof3Numbers {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st Number: ");
        int a = sc.nextInt();
        System.out.print("Enter 2nd Number: ");
        int b = sc.nextInt();
        System.out.print("Enter 3rd Number: ");
        int c = sc.nextInt();
        int sum = a + b + c;
    }
}
