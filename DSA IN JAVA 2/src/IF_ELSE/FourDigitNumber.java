package IF_ELSE;

import java.util.Scanner;

public class FourDigitNumber {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
//        if(n>999 && n<10000){
//            System.out.println(n+" is a 4 digit number");
//        }
//        else System.out.println("It is not a 4 digit number");
        if(n>999){
            if(n<10000) System.out.println("4 Digit Number");
            else System.out.println("Not a 4 Digit Number");
        }
        else System.out.println("Not a 4 Digit Number");
    }
}
